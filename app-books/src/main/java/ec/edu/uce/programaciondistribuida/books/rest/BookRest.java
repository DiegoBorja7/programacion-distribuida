package ec.edu.uce.programaciondistribuida.books.rest;

import ec.edu.uce.programaciondistribuida.books.dtos.BookDto;
import ec.edu.uce.programaciondistribuida.books.services.interfaces.BookService;
import io.smallrye.stork.Stork;
import io.smallrye.stork.api.Service;
import io.smallrye.stork.api.ServiceInstance;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Path("/libros")
@Produces(MediaType.APPLICATION_JSON)
public class BookRest {
    private final BookService bookService;

    @Inject
    public BookRest(BookService bookService) {
        this.bookService = bookService;
    }

    @GET
    public List<BookDto> getAllBooks() {
        return bookService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getBookById(@PathParam("id") String id) {
        return Optional.ofNullable(bookService.findById(id))
                .map(book -> Response.ok(book).build())
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @GET
    @Path("/test")
    @Produces(MediaType.TEXT_PLAIN)
    public String test() {
        Stork stork = Stork.getInstance();
        StringBuilder result = new StringBuilder();

        // Listar todos los servicios registrados y sus instancias
        Map<String, Service> services = stork.getServices();
        result.append("=== Servicios registrados en Stork ===\n");

        services.forEach((serviceName, svc) -> {
            List<ServiceInstance> serviceInstances = svc.getInstances()
                    .await()
                    .indefinitely();

            result.append(String.format("Servicio: %s (%d instancias)\n",
                    serviceName, serviceInstances.size()));

            serviceInstances.forEach(inst ->
                    result.append(String.format("  - ID: %d | Host: %s | Puerto: %d\n",
                            inst.getId(), inst.getHost(), inst.getPort())));
        });

        // Seleccionar una instancia de authors-api usando el Load Balancer
        Service service = stork.getService("authors-api");
        List<ServiceInstance> instances = service.getInstances()
                .await()
                .indefinitely();

        ServiceInstance selectedInstance = service.getLoadBalancer()
                .selectServiceInstance(instances);

        result.append("\n=== Instancia seleccionada (Load Balancer) ===\n");
        result.append(String.format("Selected instance: %s:%d (ID: %d)\n",
                selectedInstance.getHost(), selectedInstance.getPort(), selectedInstance.getId()));

        String output = result.toString();
        System.out.println(output);

        return output;
    }
}

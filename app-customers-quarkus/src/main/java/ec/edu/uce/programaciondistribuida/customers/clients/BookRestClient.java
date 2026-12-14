package ec.edu.uce.programaciondistribuida.customers.clients;

import ec.edu.uce.programaciondistribuida.customers.dtos.BookDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@Path("/libros")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://books-api")
public interface BookRestClient {
    @GET
    List<BookDto> getAllBooks();

    @GET
    @Path("/{id}")
    BookDto getBookById(@PathParam("id") String isbn);
}

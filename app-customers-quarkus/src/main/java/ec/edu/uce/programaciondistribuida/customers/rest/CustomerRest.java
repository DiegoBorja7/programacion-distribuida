package ec.edu.uce.programaciondistribuida.customers.rest;

import ec.edu.uce.programaciondistribuida.customers.dtos.CustomerDto;
import ec.edu.uce.programaciondistribuida.customers.services.interfaces.CustomerService;
import ec.edu.uce.programaciondistribuida.customers.services.interfaces.PurchaseOrderService;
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

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
public class CustomerRest {
    private final CustomerService customerService;
    private final PurchaseOrderService purchaseOrderService;

    @Inject
    public CustomerRest(CustomerService customerService, PurchaseOrderService purchaseOrderService) {
        this.customerService = customerService;
        this.purchaseOrderService = purchaseOrderService;
    }

    @GET
    public List<CustomerDto> getAllCustomers() {
        return customerService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getCustomerById(@PathParam("id") Integer id) {
        return Optional.ofNullable(customerService.findById(id))
                .map(customer -> Response.ok(customer).build())
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @GET
    @Path("/{id}/ordenes")
    public Response getOrdersByCustomer(@PathParam("id") Integer id) {
        if (customerService.findById(id) == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(purchaseOrderService.findByCustomerId(id)).build();
    }

    @GET
    @Path("/test")
    @Produces(MediaType.TEXT_PLAIN)
    public String testStork() {
        Stork stork = Stork.getInstance();
        StringBuilder result = new StringBuilder();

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

        Service service = stork.getService("books-api");
        List<ServiceInstance> instances = service.getInstances()
                .await()
                .indefinitely();

        result.append("\n=== Instancia seleccionada (Load Balancer) ===\n");
        if (instances.isEmpty()) {
            result.append("No hay instancias activas de books-api en Consul.\n");
        } else {
            ServiceInstance selectedInstance = service.getLoadBalancer()
                    .selectServiceInstance(instances);
            result.append(String.format("Selected instance: %s:%d (ID: %d)\n",
                    selectedInstance.getHost(), selectedInstance.getPort(), selectedInstance.getId()));
        }

        String output = result.toString();
        System.out.println(output);
        return output;
    }
}

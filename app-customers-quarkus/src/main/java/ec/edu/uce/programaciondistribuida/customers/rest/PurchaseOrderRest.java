package ec.edu.uce.programaciondistribuida.customers.rest;

import ec.edu.uce.programaciondistribuida.customers.dtos.PurchaseOrderDto;
import ec.edu.uce.programaciondistribuida.customers.services.interfaces.PurchaseOrderService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.Optional;

@Path("/ordenes")
@Produces(MediaType.APPLICATION_JSON)
public class PurchaseOrderRest {
    private final PurchaseOrderService purchaseOrderService;

    @Inject
    public PurchaseOrderRest(PurchaseOrderService purchaseOrderService) {
        this.purchaseOrderService = purchaseOrderService;
    }

    @GET
    public List<PurchaseOrderDto> getAllOrders() {
        return purchaseOrderService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getOrderById(@PathParam("id") Integer id) {
        return Optional.ofNullable(purchaseOrderService.findById(id))
                .map(order -> Response.ok(order).build())
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }
}

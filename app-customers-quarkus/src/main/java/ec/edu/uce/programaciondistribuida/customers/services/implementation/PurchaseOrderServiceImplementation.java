package ec.edu.uce.programaciondistribuida.customers.services.implementation;

import ec.edu.uce.programaciondistribuida.customers.clients.BookRestClient;
import ec.edu.uce.programaciondistribuida.customers.db.LineItem;
import ec.edu.uce.programaciondistribuida.customers.db.PurchaseOrder;
import ec.edu.uce.programaciondistribuida.customers.dtos.BookDto;
import ec.edu.uce.programaciondistribuida.customers.dtos.LineItemDto;
import ec.edu.uce.programaciondistribuida.customers.dtos.PurchaseOrderDto;
import ec.edu.uce.programaciondistribuida.customers.repo.PurchaseOrderRepository;
import ec.edu.uce.programaciondistribuida.customers.services.interfaces.PurchaseOrderService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;

@ApplicationScoped
@Transactional
public class PurchaseOrderServiceImplementation implements PurchaseOrderService {
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final BookRestClient bookRestClient;

    @Inject
    public PurchaseOrderServiceImplementation(
            PurchaseOrderRepository purchaseOrderRepository,
            @RestClient BookRestClient bookRestClient) {
        this.purchaseOrderRepository = purchaseOrderRepository;
        this.bookRestClient = bookRestClient;
    }

    private LineItemDto mapItemToDto(LineItem item) {
        BookDto book = bookRestClient.getBookById(item.getBookIsbn());
        return LineItemDto.builder()
                .idx(item.getId().getIdx())
                .bookIsbn(item.getBookIsbn())
                .quantity(item.getQuantity())
                .book(book)
                .build();
    }

    private PurchaseOrderDto mapOrderToDto(PurchaseOrder order) {
        List<LineItemDto> items = order.getLineItems() != null
                ? order.getLineItems().stream().map(this::mapItemToDto).toList()
                : List.of();

        return PurchaseOrderDto.builder()
                .id(order.getId())
                .customerId(order.getCustomer().getId())
                .customerName(order.getCustomer().getName())
                .placedOn(order.getPlacedOn())
                .deliveredOn(order.getDeliveredOn())
                .status(order.getStatus())
                .total(order.getTotal())
                .items(items)
                .build();
    }

    @Override
    public List<PurchaseOrderDto> findAll() {
        return purchaseOrderRepository.streamAll()
                .map(this::mapOrderToDto)
                .toList();
    }

    @Override
    public PurchaseOrderDto findById(Integer id) {
        return purchaseOrderRepository.findByIdOptional(id)
                .map(this::mapOrderToDto)
                .orElse(null);
    }

    @Override
    public List<PurchaseOrderDto> findByCustomerId(Integer customerId) {
        return purchaseOrderRepository.findByCustomerId(customerId)
                .stream()
                .map(this::mapOrderToDto)
                .toList();
    }
}

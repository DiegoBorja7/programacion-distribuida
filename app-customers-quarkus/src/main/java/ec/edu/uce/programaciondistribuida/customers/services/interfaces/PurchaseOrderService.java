package ec.edu.uce.programaciondistribuida.customers.services.interfaces;

import ec.edu.uce.programaciondistribuida.customers.dtos.PurchaseOrderDto;

import java.util.List;

public interface PurchaseOrderService {
    List<PurchaseOrderDto> findAll();
    PurchaseOrderDto findById(Integer id);
    List<PurchaseOrderDto> findByCustomerId(Integer customerId);
}

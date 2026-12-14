package ec.edu.uce.programaciondistribuida.customers.repo;

import ec.edu.uce.programaciondistribuida.customers.db.PurchaseOrder;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
@Transactional
public class PurchaseOrderRepository implements PanacheRepositoryBase<PurchaseOrder, Integer> {
    public List<PurchaseOrder> findByCustomerId(Integer customerId) {
        return list("customer.id", customerId);
    }
}

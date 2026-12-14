package ec.edu.uce.programaciondistribuida.customers.repo;

import ec.edu.uce.programaciondistribuida.customers.db.Customer;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CustomerRepository implements PanacheRepositoryBase<Customer, Integer> {
}

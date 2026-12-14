package ec.edu.uce.programaciondistribuida.customers.services.implementation;

import ec.edu.uce.programaciondistribuida.customers.db.Customer;
import ec.edu.uce.programaciondistribuida.customers.dtos.CustomerDto;
import ec.edu.uce.programaciondistribuida.customers.repo.CustomerRepository;
import ec.edu.uce.programaciondistribuida.customers.services.interfaces.CustomerService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
@Transactional
public class CustomerServiceImplementation implements CustomerService {
    private final CustomerRepository customerRepository;

    @Inject
    public CustomerServiceImplementation(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    private CustomerDto mapToDto(Customer customer) {
        return CustomerDto.builder()
                .id(customer.getId())
                .name(customer.getName())
                .email(customer.getEmail())
                .version(customer.getVersion())
                .build();
    }

    @Override
    public List<CustomerDto> findAll() {
        return customerRepository.streamAll()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public CustomerDto findById(Integer id) {
        return customerRepository.findByIdOptional(id)
                .map(this::mapToDto)
                .orElse(null);
    }
}

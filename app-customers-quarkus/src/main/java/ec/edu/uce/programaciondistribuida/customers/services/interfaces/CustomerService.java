package ec.edu.uce.programaciondistribuida.customers.services.interfaces;

import ec.edu.uce.programaciondistribuida.customers.dtos.CustomerDto;

import java.util.List;

public interface CustomerService {
    List<CustomerDto> findAll();
    CustomerDto findById(Integer id);
}

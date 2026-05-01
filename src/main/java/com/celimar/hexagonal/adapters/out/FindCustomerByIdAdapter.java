package com.celimar.hexagonal.adapters.out;

import com.celimar.hexagonal.adapters.out.repository.mapper.CustomerEntityMapper;
import com.celimar.hexagonal.adapters.out.repository.CustomerRepository;
import com.celimar.hexagonal.adapters.out.repository.entity.CustomerEntity;
import com.celimar.hexagonal.application.core.domain.Customer;
import com.celimar.hexagonal.application.ports.out.FindCustomerByIdOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class FindCustomerByIdAdapter implements FindCustomerByIdOutputPort {

    private final CustomerRepository customerRepository;
    private final CustomerEntityMapper customerEntityMapper;

    @Autowired
    public FindCustomerByIdAdapter(CustomerRepository customerRepository, CustomerEntityMapper customerEntityMapper) {
        this.customerRepository = customerRepository;
        this.customerEntityMapper = customerEntityMapper;
    }

    @Override
    public Optional<Customer> find(String customerId) {
        Optional<CustomerEntity> entityOptional = customerRepository.findById(customerId);
        return entityOptional.map(entity -> customerEntityMapper.toCustomer(entity));

    }
}

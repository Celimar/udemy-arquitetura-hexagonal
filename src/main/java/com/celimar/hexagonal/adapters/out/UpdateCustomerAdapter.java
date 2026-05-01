package com.celimar.hexagonal.adapters.out;

import com.celimar.hexagonal.adapters.out.repository.mapper.CustomerEntityMapper;
import com.celimar.hexagonal.adapters.out.repository.CustomerRepository;
import com.celimar.hexagonal.application.core.domain.Customer;
import com.celimar.hexagonal.application.ports.out.UpdateCustomerOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class UpdateCustomerAdapter implements UpdateCustomerOutputPort {

    private final CustomerRepository customerRepository;
    private final CustomerEntityMapper customerEntityMapper;

    @Override
    public void update(Customer customer) {
        customerRepository.save(customerEntityMapper.toCustomerEntity(customer));
    }
}

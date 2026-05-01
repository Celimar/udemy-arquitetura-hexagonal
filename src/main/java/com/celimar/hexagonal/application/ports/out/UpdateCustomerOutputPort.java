package com.celimar.hexagonal.application.ports.out;


import com.celimar.hexagonal.application.core.domain.Customer;

public interface UpdateCustomerOutputPort {

    void update(Customer customer);
}

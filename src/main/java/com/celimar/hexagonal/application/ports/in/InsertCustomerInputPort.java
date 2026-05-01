package com.celimar.hexagonal.application.ports.in;


import com.celimar.hexagonal.application.core.domain.Customer;

public interface InsertCustomerInputPort {

    void insert(Customer customer, String zipCode);
}

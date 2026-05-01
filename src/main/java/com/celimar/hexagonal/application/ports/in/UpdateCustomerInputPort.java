package com.celimar.hexagonal.application.ports.in;


import com.celimar.hexagonal.application.core.domain.Customer;
import com.celimar.hexagonal.application.core.exception.ObjectNotFoundException;

public interface UpdateCustomerInputPort {

    void update(Customer customer, String zipCode) throws ObjectNotFoundException;
}

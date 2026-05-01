package com.celimar.hexagonal.application.ports.in;

import com.celimar.hexagonal.application.core.domain.Customer;

public interface FindCustomerByIdInputPort {

    Customer find(String id);
}

package com.celimar.hexagonal.application.core.usecases;

import com.celimar.hexagonal.application.core.domain.Customer;
import com.celimar.hexagonal.application.core.exception.ObjectNotFoundException;
import com.celimar.hexagonal.application.ports.in.FindCustomerByIdInputPort;
import com.celimar.hexagonal.application.ports.out.FindCustomerByIdOutputPort;

public class FindCustomerByIdUseCase implements FindCustomerByIdInputPort {

    private FindCustomerByIdOutputPort findCustomerByIdOutputPort;

    public FindCustomerByIdUseCase(FindCustomerByIdOutputPort findCustomerByIdOutputPort) {
        this.findCustomerByIdOutputPort = findCustomerByIdOutputPort;
    }

    public Customer find(String id) {
        return findCustomerByIdOutputPort.find(id)
                .orElseThrow(() -> new ObjectNotFoundException("Customer not found"));
    }
}

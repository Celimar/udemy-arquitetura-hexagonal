package com.celimar.hexagonal.application.ports.in;

import com.celimar.hexagonal.application.core.exception.ObjectNotFoundException;

public interface DeleteCustomerByIdInputPort {

    void delete(String id) throws ObjectNotFoundException;
}

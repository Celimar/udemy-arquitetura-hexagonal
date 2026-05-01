package com.celimar.hexagonal.application.core.usecases;

import com.celimar.hexagonal.application.core.exception.ObjectNotFoundException;
import com.celimar.hexagonal.application.ports.in.DeleteCustomerByIdInputPort;
import com.celimar.hexagonal.application.ports.in.FindCustomerByIdInputPort;
import com.celimar.hexagonal.application.ports.out.DeleteCustomerByIdOutputPort;

public class DeleteCustomerUseCase implements DeleteCustomerByIdInputPort {

    private FindCustomerByIdInputPort findCustomerByIdInputPort;
    private DeleteCustomerByIdOutputPort deleteCustomerByIdOutputPort;

    public DeleteCustomerUseCase(FindCustomerByIdInputPort findCustomerByIdInputPort, DeleteCustomerByIdOutputPort deleteCustomerByIdOutputPort) {
        this.findCustomerByIdInputPort = findCustomerByIdInputPort;
        this.deleteCustomerByIdOutputPort = deleteCustomerByIdOutputPort;
    }

    @Override
    public void delete(String id) throws ObjectNotFoundException {
        findCustomerByIdInputPort.find(id);
        deleteCustomerByIdOutputPort.delete(id);
    }

}
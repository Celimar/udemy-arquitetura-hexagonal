package com.celimar.hexagonal.application.core.usecases;

import com.celimar.hexagonal.application.core.domain.Customer;
import com.celimar.hexagonal.application.core.exception.ObjectNotFoundException;
import com.celimar.hexagonal.application.ports.in.FindCustomerByIdInputPort;
import com.celimar.hexagonal.application.ports.in.UpdateCustomerInputPort;
import com.celimar.hexagonal.application.ports.out.FindAddressByZipCodeOutputPort;
import com.celimar.hexagonal.application.ports.out.UpdateCustomerOutputPort;

public class UpdateCustomerUseCase implements UpdateCustomerInputPort {

    private final FindCustomerByIdInputPort findCustomerByIdInputPort;
    private final FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort;
    private final UpdateCustomerOutputPort updateCustomerOutputPort;

    public UpdateCustomerUseCase(FindCustomerByIdInputPort findCustomerByIdInputPort,
                                 FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort,
                                 UpdateCustomerOutputPort updateCustomerOutputPort) {
        this.findCustomerByIdInputPort = findCustomerByIdInputPort;
        this.findAddressByZipCodeOutputPort = findAddressByZipCodeOutputPort;
        this.updateCustomerOutputPort = updateCustomerOutputPort;
    }

    public void update(Customer customer, String zipCode) throws ObjectNotFoundException {
        findCustomerByIdInputPort.find(customer.getId());
        var address = findAddressByZipCodeOutputPort.find(zipCode.replace("-",""));
        customer.setAddress(address);
        updateCustomerOutputPort.update(customer);
    }

}

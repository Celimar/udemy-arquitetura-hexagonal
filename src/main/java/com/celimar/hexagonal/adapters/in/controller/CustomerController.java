package com.celimar.hexagonal.adapters.in.controller;


import com.celimar.hexagonal.adapters.in.controller.mapper.CustomerMapper;
import com.celimar.hexagonal.adapters.in.controller.request.CustomerRequest;
import com.celimar.hexagonal.adapters.in.controller.response.CustomerResponse;
import com.celimar.hexagonal.application.core.domain.Customer;
import com.celimar.hexagonal.application.ports.in.DeleteCustomerByIdInputPort;
import com.celimar.hexagonal.application.ports.in.FindCustomerByIdInputPort;
import com.celimar.hexagonal.application.ports.in.InsertCustomerInputPort;
import com.celimar.hexagonal.application.ports.in.UpdateCustomerInputPort;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/customers")
public class CustomerController {

    private InsertCustomerInputPort insertCustomerInputPort;
    private FindCustomerByIdInputPort findCustomerByIdInputPort;
    private UpdateCustomerInputPort updateCustomerInputPort;
    private DeleteCustomerByIdInputPort deleteCustomerByIdInputPort;
    private CustomerMapper customerMapper;


    @Autowired
    public CustomerController(InsertCustomerInputPort insertCustomerInputPort, FindCustomerByIdInputPort findCustomerByIdInputPort, UpdateCustomerInputPort updateCustomerInputPort,
                              DeleteCustomerByIdInputPort deleteCustomerByIdInputPort, CustomerMapper customerMapper) {
        this.insertCustomerInputPort = insertCustomerInputPort;
        this.findCustomerByIdInputPort = findCustomerByIdInputPort;
        this.updateCustomerInputPort = updateCustomerInputPort;
        this.deleteCustomerByIdInputPort = deleteCustomerByIdInputPort;
        this.customerMapper = customerMapper;
    }

    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody CustomerRequest customerRequest) {
        Customer customer = customerMapper.toCustomer(customerRequest);
        insertCustomerInputPort.insert(customer, customerRequest.zipCode());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> findById(@PathVariable("id") String id) {
        Customer customer = findCustomerByIdInputPort.find(id);
        CustomerResponse response = customerMapper.toResponse(customer);
        return ResponseEntity.ok().body(response);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable("id") String id,
                                       @Valid @RequestBody CustomerRequest customerRequest) {
        Customer customer = customerMapper.toCustomer(customerRequest);
        customer.setId(id);
        updateCustomerInputPort.update(customer, customerRequest.zipCode());
        return ResponseEntity.ok().build(); //200
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") String id) {
        deleteCustomerByIdInputPort.delete(id);
        return ResponseEntity.noContent().build(); //204
    }


}

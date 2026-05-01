package com.celimar.hexagonal.adapters.in.consumer.message;

import com.celimar.hexagonal.application.core.domain.Address;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerMessage {

    private String id;
    private String name;
    private String zipCode;
    private Address address;
    private String cpf;
    private Boolean validCpf;
}

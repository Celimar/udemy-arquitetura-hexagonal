package com.celimar.hexagonal.adapters.in.controller.response;


public record CustomerResponse(
        String name,
        String zipCode,
        AddressResponse address,
        String cpf,
        Boolean validCpf)
{}


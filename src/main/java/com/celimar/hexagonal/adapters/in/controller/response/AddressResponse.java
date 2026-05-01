package com.celimar.hexagonal.adapters.in.controller.response;

public record AddressResponse(
        String id,
        String street,
        String city,
        String state)
{}


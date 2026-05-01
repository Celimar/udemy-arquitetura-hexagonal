package com.celimar.hexagonal.adapters.in.controller.request;

import jakarta.validation.constraints.NotBlank;

public record CustomerRequest(
        @NotBlank
        String name,
        @NotBlank
        String zipCode,
        @NotBlank
        String cpf)
{}


package com.celimar.hexagonal.adapters.out.client.response;

//public record AddressResponse (String street, String city, String state) {}
public record AddressResponse (String cep,
                               String logradouro,
                               String complemento,
                               String unidade,
                               String bairro,
                               String localidade,
                               String uf,
                               String estado,
                               String regiao,
                               String ibge,
                               String gia,
                               String ddd,
                               String siafi) {}


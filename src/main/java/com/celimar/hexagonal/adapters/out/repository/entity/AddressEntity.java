package com.celimar.hexagonal.adapters.out.repository.entity;


import lombok.Data;

@Data
//@Document(collation = "addresses")
public class AddressEntity {

//    @Id
//    private String id;
    private String zipCode;
    private String street;
    private String city;
    private String state;
}

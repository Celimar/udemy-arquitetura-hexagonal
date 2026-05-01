package com.celimar.hexagonal.adapters.out;

import com.celimar.hexagonal.adapters.out.client.FindAddressByZipCodeClient;
import com.celimar.hexagonal.adapters.out.client.mapper.AddressResponseMapper;
import com.celimar.hexagonal.adapters.out.client.response.AddressResponse;
import com.celimar.hexagonal.application.core.domain.Address;
import com.celimar.hexagonal.application.ports.out.FindAddressByZipCodeOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FindAddressByZipCodeAdapter implements FindAddressByZipCodeOutputPort {

    private final FindAddressByZipCodeClient findAddressByZipCodeClient;
    private final AddressResponseMapper addressResponseMapper;

    @Autowired
    public FindAddressByZipCodeAdapter(FindAddressByZipCodeClient findAddressByZipCodeClient, AddressResponseMapper addressResponseMapper) {
        this.findAddressByZipCodeClient = findAddressByZipCodeClient;
        this.addressResponseMapper = addressResponseMapper;
    }

    @Override
    public Address find(String zipCode) {
        System.out.println("Finding address by zip code " + zipCode);
        AddressResponse addressResponse = findAddressByZipCodeClient.find(zipCode);
        System.out.println("AddressResponse " + addressResponse);
        return addressResponseMapper.toAddress(addressResponse);
    }

}

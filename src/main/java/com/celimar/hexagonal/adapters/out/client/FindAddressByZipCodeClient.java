package com.celimar.hexagonal.adapters.out.client;

import com.celimar.hexagonal.adapters.out.client.response.AddressResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "findAddressByZipCodeClient",
        url = "${address.service.url}"
)
public interface FindAddressByZipCodeClient {
//    @GetMapping("/{zipCode}")
    @GetMapping("/ws/{zipcode}/json/")
    AddressResponse find(@PathVariable("zipcode") String zipCode);
}

package com.celimar.hexagonal.application.ports.out;

import com.celimar.hexagonal.application.core.domain.Address;

public interface FindAddressByZipCodeOutputPort {

    Address find(String zipCode);
}

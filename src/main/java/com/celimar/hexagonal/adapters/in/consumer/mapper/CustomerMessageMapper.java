package com.celimar.hexagonal.adapters.in.consumer.mapper;

import com.celimar.hexagonal.adapters.in.consumer.message.CustomerMessage;
import com.celimar.hexagonal.application.core.domain.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMessageMapper {

    Customer toCustomer(CustomerMessage customerMessage);
}

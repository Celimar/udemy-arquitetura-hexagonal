package com.celimar.hexagonal.adapters.out.client.mapper;

import com.celimar.hexagonal.adapters.out.client.response.AddressResponse;
import com.celimar.hexagonal.application.core.domain.Address;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface AddressResponseMapper {

    @Mapping(target = "zipCode", source = "cep")
    @Mapping(target = "street", source = ".", qualifiedByName = "combineFieldsStreet")
    @Mapping(target = "city", source = "localidade")
    @Mapping(target = "state", source = "uf")
    Address toAddress(AddressResponse addressResponse);


    @Named("combineFieldsStreet")
    default String combineFieldsStreet(AddressResponse addressResponse) {
        String result = addressResponse.logradouro() +
                ", " + addressResponse.unidade()+
                ", " + addressResponse.complemento()+
                ", "+ addressResponse.bairro();
        return result.replace(", , ", "");

    }

}

package com.celimar.hexagonal.config;

import com.celimar.hexagonal.adapters.out.*;
import com.celimar.hexagonal.application.core.usecases.DeleteCustomerUseCase;
import com.celimar.hexagonal.application.core.usecases.FindCustomerByIdUseCase;
import com.celimar.hexagonal.application.core.usecases.InsertCustomerUseCase;
import com.celimar.hexagonal.application.core.usecases.UpdateCustomerUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomerConfig {


    @Bean
    public InsertCustomerUseCase insertCustomerUseCase(FindAddressByZipCodeAdapter findAddressByZipCodeAdapter,
                                                       InsertCustomerAdapter insertCustomerAdapter, SendCpfToValidationAdaptor sendCpfToValidationAdaptor) {

        return new InsertCustomerUseCase(findAddressByZipCodeAdapter, insertCustomerAdapter, sendCpfToValidationAdaptor);
    }


    @Bean
    public FindCustomerByIdUseCase findCustomerByIdUseCase(
            FindCustomerByIdAdapter findCustomerByIdAdapter){

        return new FindCustomerByIdUseCase(findCustomerByIdAdapter);
    }


    @Bean
    public UpdateCustomerUseCase updateCustomerUseCase(FindCustomerByIdUseCase findCustomerByIdUseCase,
            FindAddressByZipCodeAdapter findAddressByZipCodeAdapter, UpdateCustomerAdapter updateCustomerAdapter) {

        return new UpdateCustomerUseCase(findCustomerByIdUseCase, findAddressByZipCodeAdapter, updateCustomerAdapter);
    }


    @Bean
    public DeleteCustomerUseCase deleteCustomerUseCase(FindCustomerByIdUseCase findCustomerByIdUseCase,
            DeleteCustomerByIdAdapter deleteCustomerByIdAdapter) {

        return new DeleteCustomerUseCase(findCustomerByIdUseCase, deleteCustomerByIdAdapter);
    }
}

package com.celimar.hexagonal.adapters.in.consumer;


import com.celimar.hexagonal.adapters.in.consumer.mapper.CustomerMessageMapper;
import com.celimar.hexagonal.adapters.in.consumer.message.CustomerMessage;
import com.celimar.hexagonal.application.ports.in.UpdateCustomerInputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ReceiveValidatedCpfConsumer {

    private final UpdateCustomerInputPort updateCustomerInputPort;
    private final CustomerMessageMapper customerMessageMapper;

    @Autowired
    public ReceiveValidatedCpfConsumer(UpdateCustomerInputPort updateCustomerInputPort, CustomerMessageMapper customerMessageMapper) {
        this.updateCustomerInputPort = updateCustomerInputPort;
        this.customerMessageMapper = customerMessageMapper;
    }


    @KafkaListener(
            topics = "${kafka.topics.cpf-validated}",
            groupId = "${kafka.group-id}",
            containerFactory = "kafkaListenerContainerFactory" // Force o uso do seu Bean
    )
//    @KafkaListener(topics = "tp-cpf-validated",
//            groupId = "hexagonal-v2",
//            containerFactory = "kafkaListenerContainerFactory" // Force o uso do seu Bean
//    )
    public void receive(CustomerMessage customerMessage) {
        System.out.println("----- Received cpf validated message: " + customerMessage);
        System.out.println("Received cpf validated message topic "+"${kafka.topics.cpf-validated}");
        System.out.println("Received cpf validated message groupId "+"${kafka.group-id}");
        updateCustomerInputPort.update(customerMessageMapper.toCustomer(customerMessage), customerMessage.getZipCode());
    }
}


/*
{
  "id":"69f3c18ee9475f5f3a8b79b9",
  "name": "Zé",
  "zipCode": "75832-011",
  "address": {
    "id": null,
    "street": "Rua Quatro, Mundinho",
    "city": "Mineiros",
    "state": "GO"
  },
  "cpf": "11111111111",
  "validCpf": false
}
* */
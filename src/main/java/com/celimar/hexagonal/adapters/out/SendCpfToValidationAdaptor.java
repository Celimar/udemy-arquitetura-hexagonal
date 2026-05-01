package com.celimar.hexagonal.adapters.out;

import com.celimar.hexagonal.application.ports.out.SendCpfToValidationOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class SendCpfToValidationAdaptor implements SendCpfToValidationOutputPort {

    @Value("${kafka.topics.cpf-validation}")
    private String topicName;

    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    public SendCpfToValidationAdaptor(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void send(String cpf) {
        System.out.println("Sending cpf validated message: " + cpf + " to topic: " + topicName);
        kafkaTemplate.send(topicName, cpf);
    }
}

package com.celimar.hexagonal.adapters.out.client;

import com.celimar.hexagonal.adapters.out.client.FindAddressByZipCodeClient;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;


@SpringBootTest
@TestPropertySource(properties = {
        "spring.main.allow-bean-definition-overriding=true",
        "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration," +
                "org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration," +
                "org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration"
})
class FindAddressByZipCodeClientTest {

    @Autowired
    private FindAddressByZipCodeClient findAddressByZipCodeClient;

    @Configuration
    @EnableFeignClients(clients = FindAddressByZipCodeClient.class)
    @Import({
            org.springframework.cloud.openfeign.FeignAutoConfiguration.class,
            org.springframework.boot.autoconfigure.http.HttpMessageConvertersAutoConfiguration.class
    })
    static class TestConfiguration {
    }

    @Test
    void findAddressByZipCodeClientFindTest() {
        var addressResponse = findAddressByZipCodeClient.find("01001000");
        System.out.println("Resposta: " + addressResponse);
        Assertions.assertNotNull(addressResponse);
    }
}
package com.sevketbuyukdemir.spring_for_apache_kafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SpringForApacheKafkaApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringForApacheKafkaApplication.class, args);
    }

}

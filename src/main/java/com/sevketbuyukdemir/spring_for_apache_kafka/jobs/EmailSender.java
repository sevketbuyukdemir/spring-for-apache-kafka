package com.sevketbuyukdemir.spring_for_apache_kafka.jobs;

import com.sevketbuyukdemir.spring_for_apache_kafka.dto.EmailDTO;
import com.sevketbuyukdemir.spring_for_apache_kafka.kafka.Producer;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Random;

@Component
@RequiredArgsConstructor
public class EmailSender {
    private final Logger logger = LogManager.getLogger(EmailSender.class);

    private final Producer producer;

    @Scheduled(fixedRate = 5000)
    public void send() {
        logger.info("Producer sends email.");
        EmailDTO email = new EmailDTO(
                String.format("%d-email", 10000 + new Random().nextInt(90000)),
                "user@sevketbuyukdemir.com",
                "Welcome!",
                "Thank you for registering!",
                "noreply@sevketbuyukdemir.com"
        );
        producer.send(email);
    }
}

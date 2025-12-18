package com.sevketbuyukdemir.spring_for_apache_kafka.kafka;

import com.sevketbuyukdemir.spring_for_apache_kafka.dto.EmailDTO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class Consumer {
    private final Logger logger = LogManager.getLogger(Consumer.class);

    @KafkaListener(topics = "email-topic")
    public void consume(EmailDTO email) {
        logger.info("Consumer: {}", email);
    }

}


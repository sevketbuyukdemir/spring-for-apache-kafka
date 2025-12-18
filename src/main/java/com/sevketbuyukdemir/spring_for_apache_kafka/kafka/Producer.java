package com.sevketbuyukdemir.spring_for_apache_kafka.kafka;

import com.sevketbuyukdemir.spring_for_apache_kafka.dto.EmailDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class Producer {
    private final KafkaTemplate<String, EmailDTO> kafkaTemplate;

    public void send(EmailDTO email) {
        kafkaTemplate.send("email-topic", email.getId(), email);
    }

}

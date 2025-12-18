package com.sevketbuyukdemir.spring_for_apache_kafka.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Data
public class EmailDTO {
    private String id;
    private String to;
    private String subject;
    private String body;
    private List<String> cc;
    private List<String> bcc;
    private String from;
    private String sentAt;

    public EmailDTO() {
    }

    public EmailDTO(String id, String to, String subject, String body, String from) {
        this.id = id;
        this.to = to;
        this.subject = subject;
        this.body = body;
        this.from = from;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.sentAt = formatter.format(LocalDateTime.now());
    }

    @Override
    public String toString() {
        return "Email{" +
                "id='" + id + '\'' +
                ", to='" + to + '\'' +
                ", subject='" + subject + '\'' +
                '}';
    }
}

package com.aquaalerta.aquaalerta;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class AquaAlertaApplication {

    @PostConstruct
    void configurarZonaHoraria() {
        TimeZone.setDefault(TimeZone.getTimeZone("America/Lima"));
    }

    public static void main(String[] args) {
        SpringApplication.run(AquaAlertaApplication.class, args);
    }
}
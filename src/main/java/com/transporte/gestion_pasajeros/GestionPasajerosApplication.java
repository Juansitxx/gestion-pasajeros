package com.transporte.gestion_pasajeros;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.transporte.gestion_pasajeros.repositorio")
@EntityScan(basePackages = "com.transporte.gestion_pasajeros.modelo")
public class GestionPasajerosApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionPasajerosApplication.class, args);
    }
}
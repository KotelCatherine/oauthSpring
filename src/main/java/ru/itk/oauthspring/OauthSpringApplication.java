package ru.itk.oauthspring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class OauthSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(OauthSpringApplication.class, args);
    }

}

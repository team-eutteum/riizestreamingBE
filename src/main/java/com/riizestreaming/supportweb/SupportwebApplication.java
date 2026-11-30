package com.riizestreaming.supportweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.app", "com.jpa", "com.riizestreaming"})
@EnableJpaRepositories(basePackages = "com.jpa.repository")
@EntityScan(basePackages = "com.jpa.entity")
public class SupportwebApplication {

	public static void main(String[] args) {
		SpringApplication.run(SupportwebApplication.class, args);
	}
}

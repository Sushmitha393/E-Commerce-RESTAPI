package com.ecomm.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@EnableFeignClients
@SpringBootApplication
public class Rapi03OrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(Rapi03OrderServiceApplication.class, args);
	}

}

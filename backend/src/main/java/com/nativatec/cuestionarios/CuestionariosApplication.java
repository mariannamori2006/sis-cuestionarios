package com.nativatec.cuestionarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class CuestionariosApplication {

	public static void main(String[] args) {
		SpringApplication.run(CuestionariosApplication.class, args);
	}

}

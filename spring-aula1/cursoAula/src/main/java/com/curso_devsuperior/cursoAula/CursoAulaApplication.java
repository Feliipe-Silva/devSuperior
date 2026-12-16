package com.curso_devsuperior.cursoAula;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CursoAulaApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(CursoAulaApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Olá, mundo!");
    }
}

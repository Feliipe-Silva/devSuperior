package com.curso_devsuperior.cursoAula.service;

import org.springframework.stereotype.Service;

@Service
public class PensionService {

    public double discaut(double amount) {
        return amount * 0.1;
    }
}

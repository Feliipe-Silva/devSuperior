package com.curso_devsuperior.cursoAula.entities;

public class Employee {

    private String name;
    private double grossSalary;

    public Employee(String name, double grossSalary) {
        this.grossSalary = grossSalary;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public double getGrossSalary() {
        return grossSalary;
    }
}

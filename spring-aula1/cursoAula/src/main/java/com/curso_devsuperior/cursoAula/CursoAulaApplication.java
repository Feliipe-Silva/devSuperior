package com.curso_devsuperior.cursoAula;

import com.curso_devsuperior.cursoAula.entities.Employee;
import com.curso_devsuperior.cursoAula.service.SalaryService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CursoAulaApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(CursoAulaApplication.class, args);
	}

    private SalaryService salaryService;

    public CursoAulaApplication(SalaryService salaryService) {
        this.salaryService = salaryService;
    }

    @Override
    public void run(String... args) throws Exception {
        Employee employee = new Employee("Maria", 4000.0);
        System.out.println(employee);
        System.out.println(employee.getName());
        System.out.println(salaryService.netSalary(employee));
    }
}

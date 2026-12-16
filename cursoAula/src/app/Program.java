package app;

import java.util.Locale;  // garante que números decimais usem ponto
import java.util.Scanner;  // ler dados digitados pelo usuário no teclado
import services.PensionService;
import services.TaxService;
import services.SalaryService;
import entities.Employee;
import services.BrazilTaxService;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Salário: ");
        double grossSalary = sc.nextDouble();

        Employee employee = new Employee( nome, grossSalary );

        // UPCASTING: subclasse tratada como superclasse (BrazilTaxService -> TaxService)
        TaxService taxService = new BrazilTaxService();
        PensionService pensionService = new PensionService();

        // INJETANDO DEPENDÊNCIAS NO CONTRUTOR
        SalaryService salaryService = new SalaryService( taxService, pensionService );

        double netSalary = salaryService.netSalary( employee );
        System.out.printf("Salário liquido = %.2f%n", netSalary);

        sc.close();
    }
}

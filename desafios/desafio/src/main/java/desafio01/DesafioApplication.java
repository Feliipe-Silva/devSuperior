package com.desafio01;

import desafio01.entities.Order;
import desafio01.services.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = {"com.desafio01", "desafio01"})
@SpringBootApplication
public class DesafioApplication implements CommandLineRunner {

    private final OrderService orderService;

    public static void main(String[] args) {
		SpringApplication.run(DesafioApplication.class, args);
	}

    public DesafioApplication(OrderService orderService) {
        this.orderService = orderService;
    }

    @Override
    public void run(String... args) throws Exception {
        Order order1 = new Order(1034, 1400, 0.0);
        Order order2 = new Order(2202, 160, 20);
        Order order3 = new Order(1187, 720, 10);

        printOrder(order1);
        printOrder(order2);
        printOrder(order3);
    }

    public void printOrder(Order order) {
        System.out.println("Pedido código: " + order.getCode());
        System.out.printf("Valor total: R$ %.2f%n%n", orderService.total(order));
    }
}

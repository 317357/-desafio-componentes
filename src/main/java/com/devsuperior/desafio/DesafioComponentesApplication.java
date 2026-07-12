package com.devsuperior.desafio;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.devsuperior.desafio.entities.Order;
import com.devsuperior.desafio.services.OrderService;

@SpringBootApplication
public class DesafioComponentesApplication implements CommandLineRunner {

    private final OrderService orderService;

    public DesafioComponentesApplication(OrderService orderService) {
        this.orderService = orderService;
    }

    public static void main(String[] args) {
        SpringApplication.run(DesafioComponentesApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

    	Order order = new Order(2282, 800.00, 10.0);

        double total = orderService.total(order);

        System.out.println("Pedido código " + order.getCode());
        System.out.printf("Valor total: R$ %.2f%n", total);
    }
}
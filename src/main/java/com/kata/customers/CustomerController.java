package com.kata.customers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Value("${mensaje.log:Ejecutando sin perfil}")
    private String mensajeLog;

    @Value("${spring.application.name:customers-app}")
    private String appName;

    @PostConstruct
    public void mostrarMensajeAmbiente() {
        System.out.println("\n=========================================");
        System.out.println(" Nombre App: " + appName);
        System.out.println(" Mensaje: " + mensajeLog);
        System.out.println("=========================================\n");
    }

    private List<Customer> customers = new ArrayList<>();

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        customers.add(customer);
        System.out.println("Nuevo cliente creado: " + customer.getName());
        return customer;
    }

    @GetMapping
    public List<Customer> getCustomers() {
        return customers;
    }
}
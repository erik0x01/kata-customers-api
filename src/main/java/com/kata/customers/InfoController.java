package com.kata.customers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/info")
public class InfoController {

    @Value("${spring.application.name}")
    private String appName;

    @Value("${mensaje.log:Ejecutando sin perfil}")
    private String mensajeLog;

    @Value("${server.port:8080}")
    private String port;

    @GetMapping
    public Map<String, String> info() {
        return Map.of(
                "app", appName,
                "message", mensajeLog,
                "port", port
        );
    }
}
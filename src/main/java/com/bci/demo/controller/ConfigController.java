package com.bci.demo.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.cloud.context.config.annotation.RefreshScope;

@RefreshScope
@RestController
@RequestMapping("/config")
public class ConfigController {

    @Value("${password.regex:Valor por defecto}")
    private String mensaje;

    @GetMapping("/mensaje")
    public String obtenerMensaje() {
        return mensaje;
    }
}

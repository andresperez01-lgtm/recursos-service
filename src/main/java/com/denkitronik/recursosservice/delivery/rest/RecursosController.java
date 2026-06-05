package com.denkitronik.recursosservice.delivery.rest;

import com.denkitronik.recursosservice.service.RecursosService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/recursos")
public class RecursosController {

    private final RecursosService service;

    public RecursosController(RecursosService service) {
        this.service = service;
    }

    @GetMapping("/costo-empleado")
    public Map<String, Object> costoEmpleado(
            @RequestParam double s,
            @RequestParam double p,
            @RequestParam double i) {

        return Map.of(
                "operacion", "costo_emp",
                "resultado", service.costoEmp(s, p, i)
        );
    }

    @GetMapping("/costo-equipo")
    public Map<String, Object> costoEquipo(
            @RequestParam int n,
            @RequestParam double c) {

        return Map.of(
                "operacion", "costo_eq",
                "resultado", service.costoEq(n, c)
        );
    }

    @GetMapping("/productividad")
    public Map<String, Object> productividad(
            @RequestParam double h,
            @RequestParam int t) {

        return Map.of(
                "operacion", "prod",
                "resultado", service.productividad(h, t)
        );
    }
}

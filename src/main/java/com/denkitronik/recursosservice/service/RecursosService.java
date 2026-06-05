package com.denkitronik.recursosservice.service;

import com.denkitronik.recursosservice.bridge.RecursosLibrary;
import org.springframework.stereotype.Service;

@Service
public class RecursosService {

    private final RecursosLibrary lib =
            RecursosLibrary.INSTANCE;

    public double costoEmp(double s, double p, double i) {
        return lib.costo_emp(s, p, i);
    }

    public double costoEq(int n, double c) {
        return lib.costo_eq(n, c);
    }

    public double productividad(double h, int t) {
        return lib.prod(h, t);
    }
}

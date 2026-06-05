package com.denkitronik.recursosservice.bridge;

import com.sun.jna.Library;
import com.sun.jna.Native;

public interface RecursosLibrary extends Library {

    RecursosLibrary INSTANCE =
            Native.load("recursospersonas", RecursosLibrary.class);

    double costo_emp(double s, double p, double i);

    double costo_eq(int n, double c);

    double prod(double h, int t);
}

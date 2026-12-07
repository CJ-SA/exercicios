package com.example;

public class Main {
    public static double calcularTotal(double VALOR, double PROMOCAO, double TAXA) {
        if (VALOR > 200.0) {
            return VALOR - (VALOR * PROMOCAO);
        }
        return VALOR + TAXA;
    }
    }

package com.example;

public class Main {
    public static double calcularTotal(double valor, double imposto, double taxa) {
        if (valor > 200.0) {
            return valor - (valor * imposto);
        }
        return valor + taxa;
    }
    }

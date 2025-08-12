package com.example.demo;

public class Calculadora {
    public int somar(int a, int b) {
        return a + b;
    }
}

    class TesteCalculadora {
    public static void main (String[] args) {
        Calculadora calc = new Calculadora();
        if (calc.somar(2,4) == 5) {
            System.out.println("Teste passou!");
        } else {
            System.out.println("Teste falhou!");
        }
    }
}



package com.example.demo;

import org.junit.Test;
import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JUnitTest {
    @Test
    public void testSomar() {
        Calculadora calc = new Calculadora();
        Assertions.assertEquals(5, calc.somar(2,3));
    }

    private void assertEquals() {
    }
}
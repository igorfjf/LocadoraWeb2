package com.igorfjf.locadoraweb.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculoServiceTest {

    @Test
    public void testCalcularValorTotal() {
        CalculoService s = new CalculoService();
        assertEquals(20.0, s.calcularValorTotal(5.0, 4), 0.0001);
    }

    @Test
    public void testCalcularValorTotal_negativo() {
        CalculoService s = new CalculoService();
        assertThrows(IllegalArgumentException.class, () -> s.calcularValorTotal(-1.0, 3));
    }
}

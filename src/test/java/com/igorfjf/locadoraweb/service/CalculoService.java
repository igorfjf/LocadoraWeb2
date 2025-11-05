package com.igorfjf.locadoraweb.service;

public class CalculoService {
    public double calcularValorTotal(double diaria, int dias){
        if(diaria < 0 || dias < 0) throw new IllegalArgumentException("Valores negativos");
        return diaria * dias;
    }
}

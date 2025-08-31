/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3_cristianlopez.model;

/**
 *
 * @author crist
 */
public class DescuentoPorcentaje extends Decorator {
    private double porcentaje;

    public DescuentoPorcentaje(Component componente, double porcentaje) {
        super(componente);
        this.porcentaje = porcentaje;
    }

    @Override
    public double aplicarDescuento(double precio) {
        return super.aplicarDescuento(precio) * (1 - porcentaje/100);
    }
}

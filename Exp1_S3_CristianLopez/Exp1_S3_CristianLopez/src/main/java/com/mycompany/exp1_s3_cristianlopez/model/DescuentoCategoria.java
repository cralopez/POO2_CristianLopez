/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3_cristianlopez.model;

/**
 *
 * @author crist
 */
public class DescuentoCategoria extends Decorator {
    private String categoriaObjetivo;

    public DescuentoCategoria(Component componente, String categoria) {
        super(componente);
        this.categoriaObjetivo = categoria;
    }

    @Override
    public double aplicarDescuento(double precio) {
        // Lógica más compleja: si el producto pertenece a esa categoría, aplica descuento
        return super.aplicarDescuento(precio) * 0.8; // Ej: 20% off
    }
}

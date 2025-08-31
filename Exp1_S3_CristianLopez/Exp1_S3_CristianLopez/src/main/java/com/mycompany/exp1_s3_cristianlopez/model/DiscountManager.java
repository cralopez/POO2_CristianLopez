/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3_cristianlopez.model;

/**
 *
 * @author crist
 */


public class DiscountManager {
    private static DiscountManager instance;
    private Component discountStrategy; // Decorator base para aplicar descuentos

    private DiscountManager() {
        // Por defecto, no hay descuento
        this.discountStrategy = null;
    }

    public static DiscountManager getInstance() {
        if (instance == null) {
            instance = new DiscountManager();
        }
        return instance;
    }

    public void setDiscountStrategy(Component discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double aplicarDescuento(double precio) {
        if (discountStrategy != null) {
            return discountStrategy.aplicarDescuento(precio);
        }
        return precio; // sin descuento
    }
}

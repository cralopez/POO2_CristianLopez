/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3_cristianlopez.model;

/**
 *
 * @author crist
 */
public class ProductoBase implements Component {
    @Override
    public double aplicarDescuento(double precio) {
        return precio; // precio base sin descuentos
    }
}

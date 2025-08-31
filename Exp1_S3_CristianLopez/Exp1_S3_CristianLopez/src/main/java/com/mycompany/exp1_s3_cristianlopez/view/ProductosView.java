/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3_cristianlopez.view;
import com.mycompany.exp1_s3_cristianlopez.model.Producto;
import java.util.List;

/**
 *
 * @author crist
 */
public class ProductosView {
    public void mostrarProductos(List<Producto> productos) {
        for (Producto p : productos) {
            System.out.println(p.getNombre() + " - $" + p.getPrecio());
        }
    }
}


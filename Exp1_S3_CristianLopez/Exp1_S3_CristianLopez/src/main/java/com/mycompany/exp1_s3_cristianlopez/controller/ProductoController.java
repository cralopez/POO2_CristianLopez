/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3_cristianlopez.controller;
import com.mycompany.exp1_s3_cristianlopez.model.Pedido;
import com.mycompany.exp1_s3_cristianlopez.model.Producto;
import java.util.List;

/**
 *
 * @author crist
 */
public class ProductoController {
    private List<Producto> productos;
    private Pedido pedido;

    public ProductoController(List<Producto> productos, Pedido pedido) {
        this.productos = productos;
        this.pedido = pedido;
    }

    public void agregarAlPedido(Producto producto) {
        pedido.agregarProducto(producto);
    }
}
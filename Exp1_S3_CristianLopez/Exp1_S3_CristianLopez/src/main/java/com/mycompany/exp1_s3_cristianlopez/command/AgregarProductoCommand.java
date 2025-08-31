/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3_cristianlopez.command;
import com.mycompany.exp1_s3_cristianlopez.model.Pedido;
import com.mycompany.exp1_s3_cristianlopez.model.Producto;

/**
 *
 * @author crist
 */
public class AgregarProductoCommand implements Command {
    private Pedido pedido;
    private Producto producto;

    public AgregarProductoCommand(Pedido pedido, Producto producto) {
        this.pedido = pedido;
        this.producto = producto;
    }

    @Override
    public void ejecutar() {
        pedido.agregarProducto(producto);
        System.out.println("Producto agregado: " + producto.getNombre());
    }
}
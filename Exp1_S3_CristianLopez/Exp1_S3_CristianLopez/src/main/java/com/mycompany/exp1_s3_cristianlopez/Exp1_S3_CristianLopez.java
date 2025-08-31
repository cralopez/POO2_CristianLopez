/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exp1_s3_cristianlopez;

import com.mycompany.exp1_s3_cristianlopez.command.AgregarProductoCommand;
import com.mycompany.exp1_s3_cristianlopez.command.Command;
import com.mycompany.exp1_s3_cristianlopez.command.EliminarProductoCommand;
import com.mycompany.exp1_s3_cristianlopez.model.Component;
import com.mycompany.exp1_s3_cristianlopez.model.DescuentoCategoria;
import com.mycompany.exp1_s3_cristianlopez.model.DescuentoPorcentaje;
import com.mycompany.exp1_s3_cristianlopez.model.DiscountManager;
import com.mycompany.exp1_s3_cristianlopez.model.Pedido;
import com.mycompany.exp1_s3_cristianlopez.model.Producto;
import com.mycompany.exp1_s3_cristianlopez.model.ProductoBase;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author crist
 */
public class Exp1_S3_CristianLopez {

   public static void main(String[] args) {

        // === 1. Creamos algunos productos ===
        Producto camisa = new Producto("Camisa", 15000, "Ropa");
        Producto pantalon = new Producto("Pantalón", 20000, "Ropa");
        Producto zapatillas = new Producto("Zapatillas", 35000, "Calzado");

        List<Producto> catalogo = new ArrayList<>();
        catalogo.add(camisa);
        catalogo.add(pantalon);
        catalogo.add(zapatillas);

        // === 2. Creamos un pedido (el carrito) ===
        Pedido pedido = new Pedido();

        // === 3. Usamos el patrón Command para agregar productos ===
        Command agregarCamisa = new AgregarProductoCommand(pedido, camisa);
        Command agregarPantalon = new AgregarProductoCommand(pedido, pantalon);

        agregarCamisa.ejecutar();
        agregarPantalon.ejecutar();

        // Mostrar productos en el pedido (sin descuentos aún)
        System.out.println("\nProductos en el carrito:");
        pedido.getProductos().forEach(p ->
            System.out.println("- " + p.getNombre() + " $" + p.getPrecio())
        );

        // === 4. Configuramos el DiscountManager (Singleton) ===
        DiscountManager dm = DiscountManager.getInstance();

        // Patrón Decorator: combinamos descuentos
        Component base = new ProductoBase(); // precio base
        Component desc10 = new DescuentoPorcentaje(base, 10);  // 10% global
        Component descCategoria = new DescuentoCategoria(desc10, "Ropa"); // +20% en ropa

        dm.setDiscountStrategy(descCategoria); // Seteamos estrategia

        // === 5. Calculamos el total con descuentos ===
        double total = pedido.calcularTotal();
        double totalConDescuento = dm.aplicarDescuento(total);

        System.out.println("\nTotal sin descuento: $" + total);
        System.out.println("Total con descuentos aplicados: $" + totalConDescuento);

        // === 6. También probamos eliminar un producto (Command) ===
        Command eliminarCamisa = new EliminarProductoCommand(pedido, camisa);
        eliminarCamisa.ejecutar();

        System.out.println("\nCarrito actualizado:");
        pedido.getProductos().forEach(p ->
            System.out.println("- " + p.getNombre() + " $" + p.getPrecio())
        );
    }
}

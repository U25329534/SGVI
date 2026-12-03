/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sgvi;

import java.util.Scanner;

/**
 * Codigo desarrollado por Zhaira
 * Modulo: busqueda de productos por codigo y validacion de stock
 */
public class busquedaproducto {

    // Busca un producto por su codigo.
    // Devuelve el producto si lo encuentra, o null si no existe.
    public static Producto buscarProducto(Producto[] productos, int cantidadProductos, String codigo) {
        for (int i = 0; i < cantidadProductos; i++) {
            if (productos[i].getCodigo().equals(codigo.trim().toUpperCase())) {
                return productos[i];
            }
        }
        return null;
    }

    // Opcion 3 del menu: Buscar producto por codigo
    public static void opcionBuscarProducto(Producto[] productos, int cantidadProductos, Scanner sc) {
        System.out.print("Ingrese el codigo del producto: ");
        String codigo = sc.nextLine();

        Producto p = buscarProducto(productos, cantidadProductos, codigo);

        if (p != null) {
            System.out.println("Producto encontrado:");
            System.out.println(p);
        } else {
            System.out.println("No existe un producto con el codigo " + codigo);
        }
    }

    // Valida la cantidad y el stock disponible.
    public static boolean validarStock(Producto p, int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor a 0.");
            return false;
        }
        if (cantidad > p.getStock()) {
            System.out.println("No se puede realizar la venta. Stock insuficiente.");
            return false;
        }
        return true;
    }
}
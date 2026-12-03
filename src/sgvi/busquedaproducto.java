/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sgvi;

import java.util.Scanner;

/**
 * Código desarrollado por Zhaira
 * Módulo: búsqueda de productos por código y validación de stock
 */
public class busquedaproducto {

    // Busca un producto por su código.
    // Devuelve el producto si lo encuentra, o null si no existe.
    public static Producto buscarProducto(Producto[] productos, int cantidadProductos, String codigo) {
        for (int i = 0; i < cantidadProductos; i++) {
            if (productos[i].getCodigo().equalsIgnoreCase(codigo.trim())) {
                return productos[i];
            }
        }
        return null;
    }

    // Opción 3 del menú: Buscar producto por código
    public static void opcionBuscarProducto(Producto[] productos, int cantidadProductos, Scanner sc) {
        System.out.print("Ingrese el código del producto: ");
        String codigo = sc.nextLine();

        Producto p = buscarProducto(productos, cantidadProductos, codigo);

        if (p != null) {
            System.out.println("Producto encontrado:");
            System.out.println(p);
        } else {
            System.out.println("No existe un producto con el código " + codigo);
        }
    }

    // Valida que la cantidad sea correcta y que alcance el stock.
    // Devuelve true si se puede realizar la venta.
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
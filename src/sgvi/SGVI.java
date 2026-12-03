package sgvi;

import java.util.Scanner;

/**
 * @author Grupo Duke
 * Menú desarrollado por Zhaira
 */
public class SGVI {

    static Producto[] productos = new Producto[20];
    static int cantidadProductos = 0;

    static Ventas[] ventas = new Ventas[50];
    static int cantidadVentas = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    registrarProducto();
                    break;
                case 2:
                    listarProductos();
                    break;
                case 3:
                    busquedaproducto.opcionBuscarProducto(productos, cantidadProductos, sc);
                    break;
                case 4:
                    registrarVenta();
                    break;
                case 5:
                    listarVentas();
                    break;
                case 6:
                    System.out.println("Saliendo del sistema. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 6);
    }

    static void mostrarMenu() {
        System.out.println("\n===== TECH STORE PERÚ =====");
        System.out.println("1. Registrar producto");
        System.out.println("2. Listar productos");
        System.out.println("3. Buscar producto");
        System.out.println("4. Registrar venta");
        System.out.println("5. Listar ventas");
        System.out.println("6. Salir");
    }

    static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }

    // ---------- Opción 1 ----------
        static void registrarProducto() {
      
        if (cantidadProductos >= 20) {
            System.out.println("No se pueden registrar más de 20 productos.");
            return;
        }
        System.out.print("Código: ");
        String codigo = sc.nextLine().trim();

        if (busquedaproducto.buscarProducto(productos, cantidadProductos, codigo) != null) {
            System.out.println("Ya existe un producto con ese código.");
            return;
        }
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Categoría: ");
        String categoria = sc.nextLine();
        double precio = leerDouble("Precio unitario: S/ ");
        int stock = leerEntero("Stock disponible: ");

        try {
            productos[cantidadProductos] = new Producto(codigo, nombre, categoria, precio, stock);
            cantidadProductos++;
            System.out.println("Producto registrado correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        }

    // ---------- Opción 2 ----------
    static void listarProductos() {
        if (cantidadProductos == 0) {
            System.out.println("No hay productos registrados.");
            return;
        }
        System.out.println("\n--- LISTA DE PRODUCTOS ---");
        for (int i = 0; i < cantidadProductos; i++) {
            System.out.println(productos[i]);
        }
    }

    // ---------- Opción 4 ----------
    static void registrarVenta() {
        if (cantidadVentas >= 50) {
            System.out.println("No se pueden registrar más de 50 ventas.");
            return;
        }
        if (cantidadProductos == 0) {
            System.out.println("Primero debe registrar productos.");
            return;
        }

        System.out.print("Fecha (dd/mm/aaaa): ");
        String fecha = sc.nextLine().trim();
        System.out.print("Nombre del cliente: ");
        String cliente = sc.nextLine();
        System.out.print("Código del producto: ");
        String codigoProducto = sc.nextLine().trim();

        Producto p = busquedaproducto.buscarProducto(productos, cantidadProductos, codigoProducto);
        if (p == null) {
            System.out.println("Producto no encontrado.");
            return;
        }

        System.out.println("Stock disponible: " + p.getStock());
        int cantidad = leerEntero("Cantidad a comprar: ");

        if (!busquedaproducto.validarStock(p, cantidad)) {
            return;
        }

        Ventas v = new Ventas(cantidadVentas + 1, fecha, cliente);
        v.calcularTotal(p.getPrecio(), cantidad);
        v.registrarVenta();
        p.disminuirStock(cantidad);

        ventas[cantidadVentas] = v;
        cantidadVentas++;
    }

    // ---------- Opción 5 ----------
    static void listarVentas() {
        if (cantidadVentas == 0) {
            System.out.println("No hay ventas registradas.");
            return;
        }
        System.out.println("\n--- LISTA DE VENTAS ---");
        for (int i = 0; i < cantidadVentas; i++) {
            System.out.println(ventas[i]);
        }
    }
}
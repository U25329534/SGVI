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
            opcion = leerEntero("Seleccione una opcion: ");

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
                    reporteGeneral();
                    break;
                case 7:
                    System.out.println("Saliendo del sistema. Hasta pronto!");
                    break;
                default:
                    System.out.println("Opcion invalida. Intente de nuevo.");
            }
        } while (opcion != 7);
    }

    static void mostrarMenu() {
        System.out.println("\n===== TECH STORE PERU =====");
        System.out.println("1. Registrar producto");
        System.out.println("2. Listar productos");
        System.out.println("3. Buscar producto");
        System.out.println("4. Registrar venta");
        System.out.println("5. Listar ventas");
        System.out.println("6. Reporte general");
        System.out.println("7. Salir");
    }

    static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
            }
        }
    }

    // ---------- Opcion 1 ----------
    static void registrarProducto() {
        if (cantidadProductos >= 20) {
            System.out.println("No se pueden registrar mas de 20 productos.");
            return;
        }

        System.out.print("Codigo: ");
        String codigo = sc.nextLine().trim();

        if (busquedaproducto.buscarProducto(productos, cantidadProductos, codigo) != null) {
            System.out.println("Ya existe un producto con ese codigo.");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Categoria: ");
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

    // ---------- Opcion 2 ----------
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

    // ---------- Opcion 4 ----------
    static void registrarVenta() {
        if (cantidadVentas >= 50) {
            System.out.println("No se pueden registrar mas de 50 ventas.");
            return;
        }
        if (cantidadProductos == 0) {
            System.out.println("Primero debe registrar productos.");
            return;
        }

        System.out.print("Codigo de venta: ");
        String codigoVenta = sc.nextLine().trim().toUpperCase();

        if (codigoVenta.equals("")) {
            System.out.println("El codigo de venta no puede estar vacio.");
            return;
        }

        // Verificar que el codigo de venta no este repetido
        for (int i = 0; i < cantidadVentas; i++) {
            if (ventas[i].getCodigoVenta().equals(codigoVenta)) {
                System.out.println("Ya existe una venta con ese codigo.");
                return;
            }
        }

        System.out.print("Nombre del cliente: ");
        String cliente = sc.nextLine().trim();
        if (cliente.equals("")) {
            System.out.println("El nombre del cliente no puede estar vacio.");
            return;
        }

        System.out.print("Codigo del producto: ");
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

        Ventas v = new Ventas(cantidadVentas + 1, codigoVenta, cliente, p, cantidad);
        p.disminuirStock(cantidad);
        ventas[cantidadVentas] = v;
        cantidadVentas++;

        System.out.println("Venta registrada correctamente.");
        v.registrarVenta();
    }

    // ---------- Opcion 5 ----------
    static void listarVentas() {
        if (cantidadVentas == 0) {
            System.out.println("No hay ventas registradas.");
            return;
        }

        System.out.println("\n--- LISTA DE VENTAS ---");
        for (int i = 0; i < cantidadVentas; i++) {
            System.out.println(ventas[i]);
            System.out.println("-------------------------");
        }
    }

    // ---------- Opcion 6 ----------
    static void reporteGeneral() {
        double ingresosTotales = 0;
        double descuentosTotales = 0;
        int indiceMayor = 0;
        int productosStockBajo = 0;

        // Acumular los ingresos y descuentos y buscar la venta mayor
        for (int i = 0; i < cantidadVentas; i++) {
            ingresosTotales += ventas[i].getTotal();
            descuentosTotales += ventas[i].getDescuento();

            if (ventas[i].getTotal() > ventas[indiceMayor].getTotal()) {
                indiceMayor = i;
            }
        }

        System.out.println("\n--- REPORTE GENERAL ---");
        System.out.println("Cantidad de ventas: " + cantidadVentas);
        System.out.printf("Ingresos totales: S/ %.2f%n", ingresosTotales);
        System.out.printf("Descuentos totales: S/ %.2f%n", descuentosTotales);

        System.out.println("\nVenta de mayor importe:");
        if (cantidadVentas > 0) {
            System.out.println(ventas[indiceMayor]);
        } else {
            System.out.println("No hay ventas registradas.");
        }

        System.out.println("\nProductos con stock menor o igual a 5:");
        for (int i = 0; i < cantidadProductos; i++) {
            if (productos[i].getStock() <= 5) {
                System.out.println(productos[i]);
                productosStockBajo++;
            }
        }

        if (productosStockBajo == 0) {
            System.out.println("No hay productos con stock bajo.");
        }
    }
}
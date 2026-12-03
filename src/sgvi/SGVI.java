/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sgvi;

/**
 *
 * @author Grupo Duke
 */
public class SGVI {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Inserte es codigo para la clase Ventas - Carlos Ferrari
        Ventas venta = new Ventas(1, "30/11/2026", "Carlos");
        
        //se llama a los metodos del objeto
        venta.calcularTotal(25.50, 4);
        venta.registrarVenta();
        
        //aqui termina el objeto Ventas
       /**aqui empieza menu
 * Código desarrollado por Zhaira
 * Módulo: desarrollo del Menú
 */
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

       
    }
    


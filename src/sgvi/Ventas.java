/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sgvi;

/**
 *
 * @author Carlos Ferrari
 */
public class Ventas {
    
    private int idVenta;
    private String fecha;
    private String cliente;
    private double total;

    public Ventas(int idVenta, String fecha, String cliente) {
        this.idVenta = idVenta;
        this.fecha = fecha;
        this.cliente = cliente;
        this.total = 0;
    }

    public double calcularTotal(double precio, int cantidad) {
        total = precio * cantidad;
        return total;
    }

    public void registrarVenta() {
        System.out.println("Venta N°: " + idVenta);
        System.out.println("Fecha: " + fecha);
        System.out.println("Cliente: " + cliente);
        System.out.println("Total: S/ " + total);
    }

}

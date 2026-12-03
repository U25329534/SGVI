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
    private String codigoVenta;
    private String cliente;
    private Producto producto;
    private int cantidad;
    private double subtotal;
    private double descuento;
    private double total;

    // Constructor
    public Ventas(int idVenta, String codigoVenta, String cliente,
                  Producto producto, int cantidad) {
        this.idVenta = idVenta;
        this.codigoVenta = codigoVenta;
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;

        calcularTotal(producto.getPrecio(), cantidad);
    }

    // Calculo del total y descuento
    public double calcularTotal(double precio, int cantidad) {
        this.cantidad = cantidad;
        subtotal = precio * cantidad;

        if (subtotal < 200) {
            descuento = 0;
        } else if (subtotal < 500) {
            descuento = subtotal * 0.05;
        } else if (subtotal < 1000) {
            descuento = subtotal * 0.10;
        } else {
            descuento = subtotal * 0.15;
        }

        total = subtotal - descuento;

        return total;
    }

    // Metodos getter
    public int getIdVenta() {
        return idVenta;
    }

    public String getCodigoVenta() {
        return codigoVenta;
    }

    public String getCliente() {
        return cliente;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDescuento() {
        return descuento;
    }

    public double getTotal() {
        return total;
    }

    // Mostrar la venta registrada
    public void registrarVenta() {
        System.out.println(toString());
    }

    // Mostrar los datos de la venta
    @Override
    public String toString() {
        return "Venta Nro: " + idVenta
                + "\nCodigo de venta: " + codigoVenta
                + "\nCliente: " + cliente
                + "\nProducto: " + producto.getNombre()
                + "\nCantidad: " + cantidad
                + "\nSubtotal: S/ " + String.format("%.2f", subtotal)
                + "\nDescuento: S/ " + String.format("%.2f", descuento)
                + "\nTotal: S/ " + String.format("%.2f", total);
    }
}
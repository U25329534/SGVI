/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sgvi;

/**
 *
 * @author Usuario
 */
public class Producto {
    //asignado a Ivan para clase prodcuto

    // Atributos del producto
    private String codigo;
    private String nombre;
    private String categoria;
    private double precio;
    private int stock;

    // Constructores
    public Producto() {
        codigo = "";
        nombre = "";
        categoria = "";
        precio = 0;
        stock = 0;
    }

    public Producto(String codigo, String nombre, String categoria, double precio, int stock) {
        setCodigo(codigo);
        setNombre(nombre);
        setCategoria(categoria);
        setPrecio(precio);
        setStock(stock);
    }

    // GETTERS Y SETTERS
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo no puede estar vacio.");
        }
        this.codigo = codigo.trim().toUpperCase();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        this.nombre = nombre.trim();
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("La categoria no puede estar vacia.");
        }
        this.categoria = categoria.trim();
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio > 0 && precio <= Double.MAX_VALUE) {
            this.precio = precio;
        } else {
            throw new IllegalArgumentException("El precio debe ser mayor a cero y finito.");
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
    }
    // Resta stock después de una venta
    public void disminuirStock(int cantidad) {
        if (cantidad <= 0 || cantidad > stock) {
            throw new IllegalArgumentException("Cantidad inválida para disminuir stock.");
        }
        this.stock -= cantidad;
    }

    @Override
public String toString() {
        return "Codigo: " + codigo + " | Nombre: " + nombre + " | Categoria: " + categoria
                + " | Precio: S/ " + String.format("%.2f", precio) + " | Stock: " + stock;
    }
}
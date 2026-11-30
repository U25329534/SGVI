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
       
    }
    
}

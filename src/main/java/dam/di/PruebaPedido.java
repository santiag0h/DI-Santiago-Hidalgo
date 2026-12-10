package dam.di;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Santi
 */
public class PruebaPedido {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Pedido prueba=new Pedido ("Santi","lo quiero sin aceitunas",2,7.00,"blanca","ternera",true);
         
        System.out.println(prueba);
        prueba.setPrecio(10);
        System.out.println(prueba);
    }
    
}

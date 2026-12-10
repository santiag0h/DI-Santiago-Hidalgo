package dam.di;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Santi
 */
public class Pedido {
    private String nombre;
    private String notas;
    private int cantidad;
    private double precio;
    private String salsa;
    private String carne;
    private boolean hacerMenu;

    public Pedido(String nombre, String Notas, int cantidad, double precio, String Salsa, String Carne, boolean hacerMenu) {
        this.nombre = nombre;
        this.notas = Notas;
        this.cantidad = cantidad;
        this.precio = precio;
        this.salsa = Salsa;
        this.carne = Carne;
        this.hacerMenu = hacerMenu;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String Notas) {
        this.notas = Notas;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getSalsa() {
        return salsa;
    }

    public void setSalsa(String Salsa) {
        this.salsa = Salsa;
    }

    public String getCarne() {
        return carne;
    }

    public void setCarne(String Carne) {
        this.carne = Carne;
    }

    public boolean isHacerMenu() {
        return hacerMenu;
    }

    public void setHacerMenu(boolean hacerMenu) {
        this.hacerMenu = hacerMenu;
    }

    @Override
    public String toString() {
        return "Pedido{" + "nombre=" + nombre + ", Notas=" + notas + ", cantidad=" + cantidad + ", precio=" + precio + ", Salsa=" + salsa + ", Carne=" + carne + ", hacerMenu=" + hacerMenu + '}';
    }
    
}

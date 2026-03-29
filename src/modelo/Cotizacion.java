/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Marco
 */
public class Cotizacion {
    private int c_productos;
    private double cantidad;
    private String descripcion;
    private double precio_unitario;
    private String n_cliente;
    
    
    public Cotizacion(){
        
    }

    public Cotizacion(int c_productos, double cantidad, String descripcion, double precio_unitario, String n_cliente) {
        this.c_productos = c_productos;
        this.cantidad = cantidad;
        this.descripcion = descripcion;
        this.precio_unitario = precio_unitario;
        this.n_cliente = n_cliente;
    }

  

    public int getC_productos() {
        return c_productos;
    }

    public double getCantidad() {
        return cantidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio_unitario() {
        return precio_unitario;
    }

    public void setC_productos(int c_productos) {
        this.c_productos = c_productos;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrecio_unitario(double precio_unitario) {
        this.precio_unitario = precio_unitario;
    }

    public String getN_cliente() {
        return n_cliente;
    }

    public void setN_cliente(String n_cliente) {
        this.n_cliente = n_cliente;
    }
    
    
    
}
//cliente, cantidad, descripcion, precio unitario
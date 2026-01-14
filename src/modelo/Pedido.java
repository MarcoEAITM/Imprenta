/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.Timestamp;
import java.util.Date;

/**
 *
 * @author Marco
 */
public class Pedido {
     private int id_pedido;
    private int id_cliente;
    private String cliente; // SOLO para mostrar en tabla
    private String descripcion;
    private Timestamp fecha_creacion;
    private Date fecha_entrega;
    private double precio;
    private double anticipo;
    private String estado;
    private String unidad_venta;
    private double cantidad;
    
    public Pedido() {
    
}

   
    
    
    
    public Pedido(int id_pedido, int id_cliente, String cliente , String descripcion, Timestamp fecha_creacion, Date fecha_entrega, double precio, double anticipo, String estado, String unidad_venta, double cantidad){
        this.id_pedido=id_pedido;
        this.id_cliente=id_cliente;
        this.cliente=cliente;
        this.descripcion=descripcion;
        this.fecha_creacion=fecha_creacion;
        this.precio=precio;
        this.fecha_entrega=fecha_entrega;
        this.anticipo=anticipo;
        this.estado=estado;
        this.unidad_venta=unidad_venta;
        this.cantidad=cantidad;
        
    }
    
    public String getCliente(){
        return cliente;
    }

    public int getId_pedido() {
        return id_pedido;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Timestamp getFecha_creacion() {
        return fecha_creacion;
    }

    public Date getFecha_entrega() {
        return fecha_entrega;
    }

    public double getPrecio() {
        return precio;
    }

    public double getAnticipo() {
        return anticipo;
    }

    public String getEstado() {
        return estado;
    }

    public String getUnidad_venta() {
        return unidad_venta;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setId_pedido(int id_pedido) {
        this.id_pedido = id_pedido;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setFecha_creacion(Timestamp fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }

    public void setFecha_entrega(Date fecha_entrega) {
        this.fecha_entrega = fecha_entrega;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setAnticipo(double anticipo) {
        this.anticipo = anticipo;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setUnidad_venta(String unidad_venta) {
        this.unidad_venta = unidad_venta;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }
    
    public void setCliente(String cliente){
        this.cliente = cliente;
    }
    
    
   
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.Timestamp;

/**
 *
 * @author Marco
 */
public class Cliente {
    private int id_cliente;
    private String nombre;
    private String telefono;
    private Timestamp fecha_registro;
    
    public Cliente(){
        
    }
    
    public Cliente(int id_cliente, String nombre, String telefono, Timestamp fecha_registro){
        this.id_cliente = id_cliente;
        this.nombre = nombre;
        this.telefono = telefono;
    }
    
    public int getId_cliente(){
        return id_cliente;
    }
    
    public void setId_cliente(int id_cliente){
        this.id_cliente = id_cliente;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    
    public String getTelefono(){
        return telefono;
    }
    
    public void setTelefono(String telefono){
        this.telefono=telefono;
    }

    public Timestamp getFecha_registro(){
        return fecha_registro;
    }
    
    public void setFecha_registro(Timestamp fecha_registro){
        this.fecha_registro=fecha_registro;
    }
    
    
    @Override
public String toString() {
    return nombre + " - " + telefono;
}


}

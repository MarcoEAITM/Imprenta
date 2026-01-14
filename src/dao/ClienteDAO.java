/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;
import modelo.Cliente;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author Marco
 */
public class ClienteDAO {
    
    public boolean insertar(Cliente c) {
        String sql = "INSERT INTO \"Clientes\"(nombre, telefono) VALUES (?, ?)";

        try (Connection conn = Conexion.Conectar();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, c.getNombre());
            pst.setString(2, c.getTelefono());
            
            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al insertar cliente: " + e.getMessage());
            return false;
        }
    }
    
    public ArrayList<Cliente> listar() {
    ArrayList<Cliente> lista = new ArrayList<>();
    String sql = "SELECT id_cliente, nombre, telefono FROM \"Clientes\" WHERE activo = true ORDER BY nombre";

    try (Connection conn = Conexion.Conectar();
         PreparedStatement pst = conn.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        while (rs.next()) {
            Cliente c = new Cliente();
            c.setId_cliente(rs.getInt("id_cliente"));
            c.setNombre(rs.getString("nombre"));
            c.setTelefono(rs.getString("telefono"));
            lista.add(c);
        }

    } catch (Exception e) {
        System.out.println("Error al listar clientes: " + e.getMessage());
    }

    return lista;
}
    
    public boolean actualizar(Cliente c) {
    String sql = "UPDATE \"Clientes\" SET nombre = ?, telefono = ? WHERE id_cliente = ?";

    try (Connection conn = Conexion.Conectar();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, c.getNombre());
        pst.setString(2, c.getTelefono());
        pst.setInt(3, c.getId_cliente());

        pst.executeUpdate();
        return true;

    } catch (Exception e) {
        System.out.println("Error al actualizar cliente: " + e.getMessage());
        return false;
    }
}

public boolean eliminarLogico(int idCliente) {
    String sql = "UPDATE \"Clientes\" SET activo = false WHERE id_cliente = ?";

    try (Connection conn = Conexion.Conectar();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, idCliente);
        pst.executeUpdate();
        return true;

    } catch (Exception e) {
        System.out.println("Error al eliminar cliente: " + e.getMessage());
        return false;
    }
}

    
}

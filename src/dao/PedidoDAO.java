/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import conexion.Conexion;
import modelo.Pedido;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author Marco
 */
public class PedidoDAO {
    
    public boolean abonar(int idPedido, double abono) {

    String sql = """
        UPDATE "Pedidos"
        SET anticipo = anticipo + ?
        WHERE id_pedido = ?
        """;

    try (Connection conn = Conexion.Conectar();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setDouble(1, abono);
        pst.setInt(2, idPedido);

        pst.executeUpdate();
        return true;

    } catch (Exception e) {
        System.out.println("Error al abonar: " + e.getMessage());
        return false;
    }
}

    public boolean insertar(Pedido p){
        String sql = "INSERT INTO \"Pedidos\"(id_cliente, descripcion, fecha_entrega, precio, anticipo, estado, unidad_venta, cantidad) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.Conectar();
             PreparedStatement pst = conn.prepareStatement(sql)){
             pst.setInt(1, p.getId_cliente());
            pst.setString(2, p.getDescripcion());
            pst.setDate(3, new java.sql.Date(p.getFecha_entrega().getTime()));
            pst.setDouble(4, p.getPrecio());
            pst.setDouble(5, p.getAnticipo());
            pst.setString(6, p.getEstado());
            pst.setString(7, p.getUnidad_venta());
            pst.setDouble(8, p.getCantidad());

            pst.executeUpdate();
            return true;
            
            
        } catch (Exception e) {
            System.out.println("Error al insertar pedido: " + e.getMessage());
            return false;
        }
        
    } 
    
    //PROBANDO
    public ArrayList<Pedido> listarPorEstado(String estado) {
    ArrayList<Pedido> lista = new ArrayList<>();

    String sql = """
        SELECT p.id_pedido,
               c.nombre AS cliente,
               p.descripcion,
               p.fecha_entrega,
               p.precio,
               p.anticipo,
               p.estado
        FROM "Pedidos" p
        INNER JOIN "Clientes" c ON p.id_cliente = c.id_cliente
        WHERE p.estado = ?
        ORDER BY p.id_pedido DESC
        """;

    try (Connection conn = Conexion.Conectar();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, estado);

        try (ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Pedido p = new Pedido();
                p.setId_pedido(rs.getInt("id_pedido"));
                p.setCliente(rs.getString("cliente"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setFecha_entrega(rs.getDate("fecha_entrega"));
                p.setPrecio(rs.getDouble("precio"));
                p.setAnticipo(rs.getDouble("anticipo"));
                p.setEstado(rs.getString("estado"));
                lista.add(p);
            }
        }

    } catch (Exception e) {
        System.out.println("Error al listar pedidos por estado: " + e.getMessage());
    }

    return lista;
}

    //PROBANDO
    
    public ArrayList<Pedido> listar() {
    ArrayList<Pedido> lista = new ArrayList<>();

    String sql = """
        SELECT p.id_pedido,
               c.nombre AS cliente,
               p.descripcion,
               p.fecha_entrega,
               p.precio,
               p.anticipo,
               p.estado
        FROM "Pedidos" p
        INNER JOIN "Clientes" c ON p.id_cliente = c.id_cliente
        ORDER BY p.id_pedido DESC
        """;

    try (Connection conn = Conexion.Conectar();
         PreparedStatement pst = conn.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        while (rs.next()) {
            Pedido p = new Pedido();
            p.setId_pedido(rs.getInt("id_pedido"));
            p.setCliente(rs.getString("cliente"));
            p.setDescripcion(rs.getString("descripcion"));
            p.setFecha_entrega(rs.getDate("fecha_entrega"));
            p.setPrecio(rs.getDouble("precio"));
            p.setAnticipo(rs.getDouble("anticipo"));
            p.setEstado(rs.getString("estado"));
            lista.add(p);
        }

    } catch (Exception e) {
        System.out.println("Error al listar pedidos: " + e.getMessage());
    }

    return lista;
}
    
    public boolean cambiarEstado(int idPedido, String nuevoEstado) {
    String sql = "UPDATE \"Pedidos\" SET estado = ? WHERE id_pedido = ?";

    try (Connection conn = Conexion.Conectar();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, nuevoEstado);
        pst.setInt(2, idPedido);

        pst.executeUpdate();
        return true;

    } catch (Exception e) {
        System.out.println("Error al cambiar estado: " + e.getMessage());
        return false;
    }
}


    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Marco
 */
public class Conexion {
    private static String URL= "jdbc:postgresql://localhost:5432/Imprenta";
    private static String USUARIO = "postgres";
    private static String PASSWORD = "mtea1997";
    
    public static Connection Conectar(){
        try {
            Connection con = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexión exitosa");
            return con;
            
        } catch (SQLException e) {
            System.out.println("Ocurrió un error en la conexión" + e.getMessage());
            return null;
        }
        
    }
            
    
}

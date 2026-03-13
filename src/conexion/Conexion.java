/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 *
 * @author Marco
 */
public class Conexion {
  
    
    public static Connection Conectar(){
        Connection conn = null;
        try {

            Properties props = new Properties();

            try (FileInputStream fis = new FileInputStream("config.properties")) {
                props.load(fis);
            }

            String host = props.getProperty("db.host");
            String port = props.getProperty("db.port");
            String database = props.getProperty("db.database");
            String user = props.getProperty("db.user");
            String password = props.getProperty("db.password");

            String url = "jdbc:postgresql://" + host + ":" + port + "/" + database;

             conn = DriverManager.getConnection(url, user, password);

        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }

        return conn;
    }
}
        
    
            
    


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vista;


import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import java.awt.CardLayout;




/**
 *
 * @author Marco
 */
public class Imprenta {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        try {
        FlatMacDarkLaf.setup(); // Cupertino Dark
    } catch (Exception e) {
        e.printStackTrace();
    }
        
        
        Inicio pantallaInicio = new Inicio();
        pantallaInicio.setVisible(true);
        pantallaInicio.setLocationRelativeTo(null);
      
        
    }
    
}

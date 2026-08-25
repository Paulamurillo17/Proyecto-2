/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema;

import javax.swing.JFrame;
import javax.swing.JOptionPane;


/**
 *
 * @author Holam
 */
public class MenuController {
    public void abreVentana(JFrame ventana){
        if (ventana==null){
            JOptionPane.showMessageDialog(null,"La ventana todavía no está disponible.");
           return; 
        }
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        
    }
    public void salir(JFrame ventanaPrincipal){
        int respuesta = JOptionPane.showConfirmDialog(ventanaPrincipal," Desea salir del sistema?","Salir.",JOptionPane.YES_OPTION);
       if(respuesta ==JOptionPane.YES_OPTION){
           System.exit(0);
       } 
    }

}

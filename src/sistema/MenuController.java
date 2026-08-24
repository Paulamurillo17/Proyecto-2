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
        if (ventana=null){
            JOptionPane.showMessajeDialog(null,"La ventana todavía no está disponible.");
           return; 
        }
    }
}

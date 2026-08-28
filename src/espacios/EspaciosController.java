/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package espacios;
import java.util.ArrayList;
/**
 *
 * @author pg610
 */
public class EspaciosController {
    private ArrayList<Espacio> espacios;
    
    public EspaciosController(){
    espacios= new ArrayList<>();
    }
    public void agregarEspacio(Espacio espacio){
    espacios.add(espacio);
    }
    
    public void eliminarEspacio(Espacio espacio){
    espacios.remove(espacio);
    }
    
    public ArrayList<Espacio>getEspacios(){
    return espacios;
    }
    
    public boolean existeEspacio(int numero) {
    for (Espacio espacio : espacios) {
        if (espacio.getNumero() == numero) {
            return true;
        }
    }
    return false;
}
   
    public Espacio buscarEspacio(int numero) {
    for (Espacio espacio : espacios) {
        if (espacio.getNumero() == numero) {
            return espacio;
        }
    }
    return null;
}
    
    }




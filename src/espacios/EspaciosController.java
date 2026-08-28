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
    
    public void eliminarEspacio(Espacio espacio) {
    if (espacio == null) {
        throw new IllegalArgumentException("No se encontró el espacio.");
    }
    if (espacio.isOcupado()) {
        throw new IllegalArgumentException("No se puede eliminar un espacio ocupado.");
    }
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
    public void actualizarEspacio(int numero, TipoEspacio tipo, double precioMensual) {
    Espacio espacio = buscarEspacio(numero);
    if (espacio == null) {
        throw new IllegalArgumentException("No se encontró el espacio.");
    }
    if (tipo == null) {
        throw new IllegalArgumentException("Debe seleccionar un tipo de espacio.");
    }
    if (precioMensual <= 0) {
        throw new IllegalArgumentException("El precio debe ser mayor que cero.");
    }
    espacio.setTipo(tipo);
    espacio.setPrecioMensual(precioMensual);
}
    public ArrayList<Espacio> filtrarEspacios(TipoEspacio tipo, String estado) {
    ArrayList<Espacio> resultados = new ArrayList<Espacio>();
    for (Espacio espacio : espacios) {
        boolean cumpleTipo = tipo == null || espacio.getTipo() == tipo;
        boolean cumpleEstado = estado == null|| estado.equals("Todos")|| (estado.equals("Disponible") && !espacio.isOcupado())|| (estado.equals("Ocupado") && espacio.isOcupado());
        if (cumpleTipo && cumpleEstado) {
            resultados.add(espacio);
        }
    }
    return resultados;
}
    
    }




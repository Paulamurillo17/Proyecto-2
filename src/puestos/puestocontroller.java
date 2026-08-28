/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package puestos;
import java.util.ArrayList;

/**
 *
 * @author pg610
 */
public class puestocontroller {
  public ArrayList<Puesto> listarPuestos() {
        ArrayList<Puesto> lista = new ArrayList<>();
        for (Puesto puesto : Puesto.values()) {
            lista.add(puesto);
        }
        return lista;
    }
  public Puesto obtenerPuestoPorTexto(String texto) {
        switch (texto) {
            case "Administrador": 
                return Puesto.ADMINISTRADOR;
            case "Recepcionista":
                return Puesto.RECEPCIONISTA;
            case "Encargado Bodega":
                return Puesto.ENCARGADO_BODEGA;
            case "Mantenimiento": 
                return Puesto.MANTENIMIENTO;
            case "Operario Carga": 
                return Puesto.OPERARIO_CARGA;
            default: return null;
        }
  }
  public String obtenerTextoPuesto(Puesto puesto) {
        switch (puesto) {
            case ADMINISTRADOR:
                return "Administrador";
            case RECEPCIONISTA: 
                return "Recepcionista";
            case ENCARGADO_BODEGA:
                return "Encargado Bodega";
            case MANTENIMIENTO:
                return "Mantenimiento";
            case OPERARIO_CARGA: 
                return "Operario Carga";
            default: return "";
        }
    }
}


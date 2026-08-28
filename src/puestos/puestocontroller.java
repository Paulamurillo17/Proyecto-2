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
        ArrayList<Puesto> lista = new ArrayList<Puesto>();

        for (Puesto puesto : Puesto.values()) {
            lista.add(puesto);
        }
        return lista;
    }
    public Puesto obtenerPuestoPorTexto(String texto) {
        for (Puesto puesto : Puesto.values()) {
            if (puesto.getNombreMostrado().equals(texto)) {
                return puesto;
            }
        }
        return null;
    }
    public String obtenerTextoPuesto(Puesto puesto) {
        if (puesto == null) {
            return "";
        }
        return puesto.getNombreMostrado();
    }
}

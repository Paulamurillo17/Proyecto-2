/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package espacios;
/**
 *
 * @author pg610
 */
public class Espacio {
   private int numero;
   private double tamano;
   private double precioMensual;
   private boolean ocupado;

    public int getNumero() {
        return numero;
    }

    public double getTamano() {
        return tamano;
    }

    public double getPrecioMensual() {
        return precioMensual;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public Espacio(int numero, double tamano, double precioMensual) {
        this.numero = numero;
        this.tamano = tamano;
        this.precioMensual = precioMensual;
        this.ocupado = false;
    }
   
   
}

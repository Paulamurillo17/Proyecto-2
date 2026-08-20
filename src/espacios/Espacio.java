/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package espacios;
import tipoEspacios.TipoEspacio;
/**
 *
 * @author pg610
 */
public class Espacio {
   private int numero;
   private double tamano;
   private double precioMensual;
   private boolean ocupado;
   private TipoEspacio tipo;
   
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
    public TipoEspacio getTipo() {
        return tipo;
    }

    public Espacio(int numero, TipoEspacio tipo) {
        this.numero = numero;
        this.tamano = tipo.getTamano();
        this.precioMensual = tipo.getPrecio();
        this.ocupado = false;
        this.tipo = tipo;
    }
}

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
    public void setTipo(TipoEspacio tipo) {
    this.tipo = tipo;
    this.tamano = tipo.getTamano();
    this.precioMensual = tipo.getPrecio();
}
    public void setPrecioMensual(double precioMensual) {
    this.precioMensual = precioMensual;
}

    public Espacio(int numero, TipoEspacio tipo) {
        this.numero = numero;
        this.tamano = tipo.getTamano();
        this.precioMensual = tipo.getPrecio();
        this.ocupado = false;
        this.tipo = tipo;
       
    }
    public void ocuparEspacio() throws EspacioOcupadoException {
      if (this.ocupado) {
            throw new EspacioOcupadoException("El espacio " + numero + "está ocupado.");
        } this.ocupado = true;
    }

    public void liberarEspacio()throws EspacioLibreException {
       if (!this.ocupado) {
            throw new EspacioLibreException("El espacio " + numero + "está libre.");
        } this.ocupado = false;
    }
}
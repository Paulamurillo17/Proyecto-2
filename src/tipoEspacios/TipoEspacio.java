/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tipoEspacios;

/**
 *
 * @author pg610
 */
public enum TipoEspacio {
    PEQUENO(5,25000),
    MEDIANO(10,45000),
    GRANDE(20,70000);
    
    private double tamano;
    private double precio;

    public double getTamano() {
        return tamano;
    }

    public double getPrecio() {
        return precio;
    }

    private TipoEspacio(double tamano, double precio) {
        this.tamano = tamano;
        this.precio = precio;
    }
}

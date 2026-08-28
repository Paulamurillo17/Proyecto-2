/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modeloServicios;

/**
 *
 * @author ylpjk
 */
public class Servicio {
    private String nombre;
    private String descripcion;
    private int codigo;
    private double precio;

    
    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }
    public int getCodigo() {
        return codigo;
    }

    public double getPrecio() {
        return precio;
    }

    public void actualizarInformacion(String nuevaDescripcion, double nuevoPrecio) {
    descripcion = nuevaDescripcion;
    precio = nuevoPrecio;
    }

    public Servicio(int codigo, String nombre, String descripcion, double precio) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.codigo = codigo;
        this.precio = precio;
    }
    
    
    
}

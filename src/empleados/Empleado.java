/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empleados;
import puestos.Puesto;

/**
 *
 * @author pg610
 */
public class Empleado {
  private String identificacion;
  private String nombrecompleto;
  private int telefono;
  private Puesto puesto;
  private double salario;

    public String getIdentificacion() {
        return identificacion;
    }

    public String getNombrecompleto() {
        return nombrecompleto;
    }

    public int getTelefono() {
        return telefono;
    }

    public Puesto getPuesto() {
        return puesto;
    }

    public double getSalario() {
        return salario;
    }

    public Empleado(String identificacion, String nombrecompleto, int telefono, Puesto puesto, double salario) {
        this.identificacion = identificacion;
        this.nombrecompleto = nombrecompleto;
        this.telefono = telefono;
        this.puesto = puesto;
        this.salario = puesto.getSalario();
    }
  
  
}

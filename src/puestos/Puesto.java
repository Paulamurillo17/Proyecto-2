/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package puestos;

/**
 *
 * @author pg610
 */
public enum Puesto {
    ADMINISTRADOR("Administrador", 950000),
    RECEPCIONISTA("Recepcionista", 700000),
    ENCARGADO_BODEGA("Encargado de Bodega", 650000),
    MANTENIMIENTO("Mantenimiento", 600000),
    OPERARIO_CARGA("Operario de Cargas", 575000);
    private String nombreMostrado;
    private double salario;
    private Puesto(String nombreMostrado, double salario) {
        this.nombreMostrado = nombreMostrado;
        this.salario = salario;
    }
    public String getNombreMostrado() {
        return nombreMostrado;
    }
    public double getSalario() {
        return salario;
    }
}

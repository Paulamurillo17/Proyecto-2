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
    ADMINISTRADOR(950000),
    RECEPCIONISTA(700000),
    ENCARGADO_BODEGA(650000),
    MANTENIMIENTO(600000),
    OPERARIO_CARGA(575000);
    
   private double salario;

    public double getSalario() {
        return salario;
    }

    private Puesto(double salario) {
        this.salario = salario;
    }  
}

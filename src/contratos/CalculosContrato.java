/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contratos;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author Holam
 */
public class CalculosContrato {
     private final double PORCENTAJE_IMPUESTO = 0.13;
     public int calcular(LocalDate fechaInicio, LocalDate fechaFinal) throws ExcepcionContrato{
         if (fechaInicio==null || fechaFinal ==null ){
             throw new ExcepcionContrato("Debe de poner las dos fechas tio. ");
         }
         if (!fechaFinal.isAfter(fechaInicio)){
             throw new ExcepcionContrato("La fecha final debe ser despues a la inicial. ");
         }
         int dias = (int) ChronoUnit.DAYS.between(
                fechaInicio, fechaFinal) + 1;
         return dias;
     }
       private double redondear(double cantidad) {
        return Math.round(cantidad * 100.0) / 100.0;
    }
     public int calcularPeriodos(int cantidadDias){
         int periodos = (cantidadDias + 29) /30;
         return periodos;
     }
     public double calcularTotal(double precioMensual, int cantidadPeriodos, double precioServicios){
        double alquiler = precioMensual * cantidadPeriodos;
        double total = alquiler + precioServicios; 
        return redondear(total);
    }
      public double calcularSubtotal(double total) {
        double subtotal = total / (1 + PORCENTAJE_IMPUESTO);
        return redondear(subtotal);
    }
     public double calcularImpuestos(double total) {
        double subtotal = calcularSubtotal(total);
        double impuestos = total - subtotal;

        return redondear(impuestos);
     }
    
}    


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contratos;

/**
 *
 * @author Holam
 */
public class CalculosContrato {
     private final double PORCENTAJE_IMPUESTO = 0.13;
     public int calcular(LocalDate fechaInicio, LOcalDate fechaFinal) throws ExcepcionContrato{
         if (fechaInicio==null || fechaFinal ==null ){
             throw new ExcepcionContrato("Debe de poner las dos fechas tio. ")
         }
     }
}

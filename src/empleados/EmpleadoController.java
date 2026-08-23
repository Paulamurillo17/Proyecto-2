/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empleados;
import java.util.ArrayList;
/**
 *
 * @author pg610
 */
public class EmpleadoController {
    
   private ArrayList<Empleado> empleados;
    
   public EmpleadoController(){
   empleados= new ArrayList<>();
   }
   
   public void agregarEmpleado(Empleado empleado) {
    empleados.add(empleado);
}
   public void EliminarEmpleado(Empleado empleado){
   empleados.remove(empleado);
   }
   public boolean existeEmpleado(String identificacion) {
    for (Empleado empleado : empleados) {
        if (empleado.getIdentificacion().equals(identificacion)) {
            return true;
        }
    }
    return false;
}
   
   public void ActualizarEmpleado(Empleado empleado){
   if(existeEmpleado(empleado.getIdentificacion())){
    throw new IllegalArgumentException(
            "La identificación ya está registrada."
        );
   }
   
       
   }
   
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contratos;
import controladorServicios.ControladorServicio;
import controladorclientes.ControladorCliente;
import espacios.EspaciosController;
import java.util.LinkedList;
import java.time.LocalDate;
import modeloCliente.Cliente;
import espacios.Espacio;
import espacios.TipoEspacio;
import java.util.ArrayList;
import modeloServicios.Servicio;
import espacios.EspacioLibreException;
import espacios.EspacioOcupadoException;

/**
 *
 * @author Holam
 */
public class ContratoController {
      private ControladorCliente controladorCliente;
      private EspaciosController controladorEspacios;
      private ControladorServicio controladorServicio;
      private LinkedList<Contrato> contratos;
      private int numeroSiguiente;
      public ContratoController(ControladorCliente controladorCliente, EspaciosController controladorEspacios, ControladorServicio controladorServicio) {
      this.controladorCliente = controladorCliente;    
      this.controladorEspacios = controladorEspacios;    
      this.controladorServicio = controladorServicio;    
      contratos=  new LinkedList<Contrato>();
      numeroSiguiente=1;
    }
    public Cliente validarCliente(String identificacion)throws ExcepcionContrato {
        if (identificacion == null || identificacion.trim().isEmpty()){
        throw new ExcepcionContrato("Debe ingresar la identificación del cliente.");
    }
    Cliente cliente = controladorCliente.buscarCliente(
            identificacion.trim());
    if (cliente == null) {
        throw new ExcepcionContrato("El cliente no se encuentra registrado.");
    }
    return cliente;  
    }
    private void validarFechas(LocalDate fechaInicio,LocalDate fechaFinal)throws ExcepcionContrato {
    CalculosContrato calculos = new CalculosContrato();
    calculos.calcular(fechaInicio, fechaFinal);
    if (fechaInicio.isBefore(LocalDate.now())) {
        throw new ExcepcionContrato( "La fecha inicial no puede ser anterior a hoy.");
        }
    }
    public ArrayList<Espacio> buscarEspaciosDisponibles(TipoEspacio tipo,LocalDate fechaInicio,LocalDate fechaFinal)throws ExcepcionContrato {
        validarFechas(fechaInicio, fechaFinal);
    if (tipo == null) {
        throw new ExcepcionContrato("Debe seleccionar un tipo de espacio.");
    }
    ArrayList<Espacio> disponibles =new ArrayList<Espacio>();
        for(Espacio espacio : controladorEspacios.getEspacios()){
            boolean mismoTipo = espacio.getTipo()==tipo;
            boolean libreFechas=!existeConflicto(espacio,fechaInicio,fechaFinal);
            boolean libreActual=!espacio.isOcupado();
            boolean inicioFuturo=fechaInicio.isAfter(LocalDate.now());
            if (mismoTipo && libreFechas && (libreActual|| inicioFuturo)){
            disponibles.add(espacio);
        }       
    }
    return disponibles;
}   
    private boolean existeConflicto(Espacio espacio,LocalDate fechaInicio,LocalDate fechaFinal){
        for(Contrato contrato : contratos){
            boolean mismoCampo=contrato.getEspacio().getNumero()==espacio.getNumero();
            boolean estadoReserva =contrato.getEstado() == EstadeContrato.PENDIENTE|| contrato.getEstado()== EstadeContrato.ACTIVO;
            boolean fechasChocan =!fechaFinal.isBefore(contrato.getFechaInicio())&& !fechaInicio.isAfter( contrato.getFechaFinal());

        if (mismoCampo&& estadoReserva&& fechasChocan) {
            return true;
        }
    } return false;}
    public Contrato crearContrato(String identificacionCliente,TipoEspacio tipoEspacio,LocalDate fechaInicio,LocalDate fechaFinal,ArrayList<Servicio> servicios)throws ExcepcionContrato {
        Cliente cliente =validarCliente(identificacionCliente);
        ArrayList<Espacio> disponibles =buscarEspaciosDisponibles(tipoEspacio,fechaInicio,fechaFinal);
            if (disponibles.isEmpty()) {
                throw new ExcepcionContrato("No existen espacios disponibles "+ "para las fechas seleccionadas.");
            }
            Espacio espacioAsignado = disponibles.get(0);
            Contrato contrato = new Contrato(numeroSiguiente,cliente,espacioAsignado,fechaInicio,fechaFinal,servicios);
            contratos.add(contrato);
            numeroSiguiente++;
            return contrato;
}
    
    
}
    
    
    
    
    
    
    
    
    
   
    
       


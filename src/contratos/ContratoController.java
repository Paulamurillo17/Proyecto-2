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
    public Contrato buscarContrato(int numeroContrato) throws ExcepcionContrato {
    for (Contrato contrato : contratos) {
        if (contrato.getNumeroContrato() == numeroContrato) {
            return contrato;
        }
    }
    throw new ExcepcionContrato("No se encontró el contrato.");
}

public void activarContrato(int numeroContrato) throws ExcepcionContrato {
    Contrato contrato = buscarContrato(numeroContrato);
    if (contrato.getEstado() != EstadeContrato.PENDIENTE) {
        throw new ExcepcionContrato("El contrato debe estar pendiente.");
    }
    try {
        contrato.getEspacio().ocuparEspacio();
        contrato.activar();
    } catch (EspacioOcupadoException ex) {
        throw new ExcepcionContrato(ex.getMessage());
    }
}
public void finalizarContrato(int numeroContrato) throws ExcepcionContrato {
    Contrato contrato = buscarContrato(numeroContrato);

    if (contrato.getEstado() != EstadeContrato.ACTIVO) {
        throw new ExcepcionContrato("El contrato debe estar activo.");
    }
    try {
        contrato.getEspacio().liberarEspacio();
        contrato.finalizar();
    } catch (EspacioLibreException ex) {
        throw new ExcepcionContrato(ex.getMessage());
    }
}
public void cancelarContrato(int numeroContrato) throws ExcepcionContrato {
    Contrato contrato = buscarContrato(numeroContrato);
    contrato.cancelar();
}
public ArrayList<Contrato> filtrarContratos(String numeroTexto,String clienteTexto, String espacioTexto, LocalDate fecha,EstadeContrato estado) 
        throws ExcepcionContrato {ArrayList<Contrato> resultados = new ArrayList<Contrato>();
        int numero = -1;
    if (numeroTexto != null && !numeroTexto.trim().isEmpty()) {
        try {
            numero = Integer.parseInt(numeroTexto.trim());
        } catch (NumberFormatException ex) {
            throw new ExcepcionContrato("El número de contrato debe ser numérico.");
        }
    }
    String filtroCliente = "";
    if (clienteTexto != null) {
        filtroCliente = clienteTexto.trim().toLowerCase();
    }
    String filtroEspacio = "";
    if (espacioTexto != null) {
        filtroEspacio = espacioTexto.trim();
    }
    for (Contrato contrato : contratos) {
        boolean cumpleNumero = numero == -1 || contrato.getNumeroContrato() == numero;
        String datosCliente = contrato.getCliente().getIdentificacion()+ " " + contrato.getCliente().getNombre()+ " " + contrato.getCliente().getApellidos();
        boolean cumpleCliente = filtroCliente.isEmpty() || datosCliente.toLowerCase().contains(filtroCliente);
        String numeroEspacio = String.valueOf(contrato.getEspacio().getNumero());
        boolean cumpleEspacio = filtroEspacio.isEmpty() || numeroEspacio.contains(filtroEspacio);
        boolean cumpleFecha = fecha == null || (!fecha.isBefore(contrato.getFechaInicio()) && !fecha.isAfter(contrato.getFechaFinal()));
        boolean cumpleEstado = estado == null || contrato.getEstado() == estado;
        if (cumpleNumero && cumpleCliente && cumpleEspacio && cumpleFecha && cumpleEstado) {
            resultados.add(contrato);
        }
    }
    return resultados;
}
public ArrayList<Servicio> obtenerServicios() {
    return controladorServicio.obtenerServicios();
}
public boolean clienteTieneContratosVigentes(String identificacion) {
    for (Contrato contrato : contratos) {
        boolean mismoCliente = contrato.getCliente().getIdentificacion().equals(identificacion);
        boolean contratoVigente= contrato.getEstado() == EstadeContrato.PENDIENTE|| contrato.getEstado() == EstadeContrato.ACTIVO;
        if (mismoCliente && contratoVigente) {
            return true;
        }
    }

    return false;
}
public boolean servicioEstaEnUso(int codigoServicio) {
    for (Contrato contrato : contratos) {
        boolean contratoVigente = contrato.getEstado() == EstadeContrato.PENDIENTE || contrato.getEstado() == EstadeContrato.ACTIVO;
        if (contratoVigente) {
            for (Servicio servicio : contrato.getServicios().values()) {
                if (servicio.getCodigo() == codigoServicio) {
                    return true;
                }
            }
        }
    }
    return false;
}
public LinkedList<Contrato> getContratos() {
    return contratos;
}
}

    
    
    
    
    
    
    
    
    
   
    
       


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contratos;
import espacios.Espacio;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import modeloCliente.Cliente;
import modeloServicios.Servicio;
/**
 *
 * @author Holam
 */
public class Contrato {
     private int numeroContrato;
    private Cliente cliente;
    private Espacio espacio;
    private LocalDate fechaInicio;
    private LocalDate fechaFinal;
    private EstadeContrato estado;
    private HashMap<Integer, Servicio> servicios;
     private int cantidadDias;
    private int cantidadPeriodos;
    private double subtotal;
    private double impuestos;
    private double total;
    public Contrato(int numeroContrato, Cliente cliente, Espacio espacio, LocalDate fechaInicio,LocalDate fechaFinal,ArrayList<Servicio> listaServicios)
    throws ExcepcionContrato{
    if(cliente==null){
        throw new ExcepcionContrato( "Debe marcar un cliente.");
    } if (espacio == null ){
        throw new ExcepcionContrato( "Debe marcar un espacio.");
    }
     this.numeroContrato = numeroContrato;
        this.cliente = cliente;
        this.espacio = espacio;
        this.fechaInicio = fechaInicio;
        this.fechaFinal = fechaFinal;
        this.estado = EstadeContrato.PENDIENTE;
        servicios = new HashMap<Integer, Servicio>();
         if (listaServicios != null) {
            for (Servicio servicio : listaServicios) {
                servicios.put( servicio.getCodigo(),servicio);
            }      
        }
         calcularCostos();
    } 
     public void calcularCostos()
            throws ExcepcionContrato {
        CalculosContrato calculos = new CalculosContrato();
        cantidadDias = calculos.calcular(fechaInicio,fechaFinal);
        cantidadPeriodos = calculos.calcularPeriodos(cantidadDias);
        double precioServicios = 0;
        for (Servicio servicio : servicios.values()) {
            precioServicios = precioServicios + servicio.getPrecio();
        }
        total = calculos.calcularTotal (espacio.getPrecioMensual(), cantidadPeriodos, precioServicios);
        subtotal = calculos.calcularSubtotal(total);
        impuestos = calculos.calcularImpuestos(total);
    }
    public void activar()
            throws ExcepcionContrato {
        if (estado != EstadeContrato.PENDIENTE) {
            throw new ExcepcionContrato("Solo se puede activar un contrato pendiente.");
        }
        estado = EstadeContrato.ACTIVO;
    }
    public void finalizar()
            throws ExcepcionContrato {
        if (estado != EstadeContrato.ACTIVO) {
            throw new ExcepcionContrato("Solo se puede finalizar un contrato activo.");
        }
        estado = EstadeContrato.FINALIZADO;
    }
    public void cancelar()
            throws ExcepcionContrato {
        if (estado != EstadeContrato.PENDIENTE) {
            throw new ExcepcionContrato("Solo es valido cancelar un contrato pendiente.");
        }
        estado = EstadeContrato.CANCELADO;
    }
    public int getNumeroContrato() {
        return numeroContrato;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Espacio getEspacio() {
        return espacio;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFinal() {
        return fechaFinal;
    }

    public EstadeContrato getEstado() {
        return estado;
    }

    public HashMap<Integer, Servicio> getServicios() {
        return servicios;
    }

    public int getCantidadDias() {
        return cantidadDias;
    }

    public int getCantidadPeriodos() {
        return cantidadPeriodos;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getImpuestos() {
        return impuestos;
    }
    
    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "Contrato " + numeroContrato + " - " + cliente.getNombre() + " " + cliente.getApellidos();
    }
}

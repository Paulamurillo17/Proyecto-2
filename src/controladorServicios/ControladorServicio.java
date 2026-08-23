/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladorServicios;

import java.util.ArrayList;
import modeloServicios.Servicio;
import excepciones.ServicioExcepcion;
/**
 *
 * @author ylpjk
 */
public class ControladorServicio {
    
    private ArrayList<Servicio> servicios;
    private int siguienteCodigo;

    public void agregarServicio(String nombre,
            String descripcion,
            double precio)
            throws ServicioExcepcion {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ServicioExcepcion(
                    "El nombre del servicio es obligatorio"
            );
        }

        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new ServicioExcepcion(
                    "La descripción del servicio "
            );
        }
        
        if (precio <= 0) {
            throw new ServicioExcepcion(
                    "El precio debe ser mayor que cero"
            );
        }

        Servicio servicio = new Servicio(
                siguienteCodigo,
                nombre,
                descripcion,
                precio
        );

        servicios.add(servicio);

        siguienteCodigo++;

    }

    public Servicio buscarServicio(int codigo) {
        for (Servicio servicio : servicios) {
            if (servicio.getCodigo() == codigo) {
                return servicio;
            }
        }

        return null;
    }

    public void actualizarServicio(int codigo,
            String descripcion,
            double precio)
            throws ServicioExcepcion {

        Servicio servicio = buscarServicio(codigo);
        if (servicio == null) {
            throw new ServicioExcepcion(
                    "No se encontró un servicio con ese código"
            );
        }

        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new ServicioExcepcion(
                    "La descripción es obligatoria"
            );
        }

        if (precio <= 0) {
            throw new ServicioExcepcion(
                    "El precio debe ser mayor que cero"
            );
        }

        servicio.setDescripcion(descripcion);
        servicio.setPrecio(precio);
    }

    public void eliminarServicio(int codigo)
            throws ServicioExcepcion {

        Servicio servicio = buscarServicio(codigo);
        if (servicio == null) {
            throw new ServicioExcepcion(
                    "No se encontró un servicio con ese código"
            );
        }
        servicios.remove(servicio);
    }

    public ArrayList<Servicio> obtenerServicios() {
        return servicios;
    }
    
    public ArrayList<Servicio> buscarServiciosPorNombre(String nombre) {
        ArrayList<Servicio> resultado = new ArrayList<>();
        for (Servicio servicio : servicios) {
            if (servicio.getNombre().toLowerCase()
                    .contains(nombre.toLowerCase())) {
                resultado.add(servicio);
            }
        }
        return resultado;
    }

    public ControladorServicio(ArrayList<Servicio> servicios, int siguienteCodigo) {
        this.servicios = servicios;
        this.siguienteCodigo = siguienteCodigo;
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladorclientes;
import java.util.ArrayList;
import modeloCliente.Cliente;
import excepciones.ClienteExcepcion;
/**
 *
 * @author ylpjk
 */
public class ControladorCliente {
    
     private ArrayList<Cliente> clientes;
     
     
      public void agregarCliente(Cliente cliente) throws ClienteExcepcion {
        if (cliente == null) {
            throw new ClienteExcepcion("El cliente no puede ser nulo");
        }

        if (cliente.getIdentificacion() == null ||
            cliente.getIdentificacion().trim().isEmpty()) {
            throw new ClienteExcepcion("La identificación es obligatoria");
        }

        if (cliente.getNombre() == null ||
            cliente.getNombre().trim().isEmpty()) {
            throw new ClienteExcepcion("El nombre es obligatorio");
        }

        if (cliente.getApellidos() == null ||
            cliente.getApellidos().trim().isEmpty()) {
            throw new ClienteExcepcion("Los apellidos son obligatorios");
        }

        if (cliente.getFechaNacimiento() == null) {
            throw new ClienteExcepcion(
                    "La fecha de nacimiento es obligatoria"
            );
        }
        if (cliente.getFechaNacimiento().isAfter(java.time.LocalDate.now())) {
            throw new ClienteExcepcion(
                     "La fecha de nacimiento no puede ser futura."
            );
        }

        if (cliente.getTelefono() == null ||
            cliente.getTelefono().trim().isEmpty()) {
            throw new ClienteExcepcion("El numero de telefono es obligatorio");
        }

        if (cliente.getCorreo() == null ||
            cliente.getCorreo().trim().isEmpty()) {
            throw new ClienteExcepcion(
                    "El correo electronico es obligatorio"
            );
        }

        if (buscarCliente(cliente.getIdentificacion()) != null) {
            throw new ClienteExcepcion(
                    "La identificación ya se encuentra registrada"
            );
        }

        
        clientes.add(cliente);
    }
      
    public Cliente buscarCliente(String identificacion) {
        for (Cliente cliente : clientes) {
            if (cliente.getIdentificacion().equals(identificacion)) {
                return cliente;
            }
        }
        return null;
    }

    public void actualizarCliente(String identificacion,
            String nombre,
            String apellidos,
            String telefono,
            String correo)
            throws ClienteExcepcion {

        Cliente cliente = buscarCliente(identificacion);
        if (cliente == null) {
            throw new ClienteExcepcion(
                    "No se encontró un cliente con esa identificación"
            );
        }
        
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ClienteExcepcion("El nombre es obligatorio");
        }

        if (apellidos == null || apellidos.trim().isEmpty()) {
            throw new ClienteExcepcion("Los apellidos son obligatorios");
        }

        if (telefono == null || telefono.trim().isEmpty()) {
            throw new ClienteExcepcion("El teléfono es obligatorio");
        }

        if (correo == null || correo.trim().isEmpty()) {
            throw new ClienteExcepcion(
                    "El correo electrónico es obligatorio"
            );
        }
        cliente.setNombre(nombre);
        cliente.setApellidos(apellidos);
        cliente.setTelefono(telefono);
        cliente.setCorreo(correo);
    }

    public void eliminarCliente(String identificacion)
            throws ClienteExcepcion {
        Cliente cliente = buscarCliente(identificacion);

        if (cliente == null) {
            throw new ClienteExcepcion(
                    "No se encontró un cliente con esa identificación."
            );
        }

       // clientes.remove(cliente);
    }

    public ArrayList<Cliente> filtrarPorNombre(String nombre) {
        ArrayList<Cliente> resultado = new ArrayList<>();
        for (Cliente cliente : clientes) {
            if (cliente.getNombre().toLowerCase()
                    .contains(nombre.toLowerCase())) {
                resultado.add(cliente);
            }
        }
        return resultado;
    }

    public ArrayList<Cliente> obtenerClientes() {
        return clientes;
    }

    public ControladorCliente(ArrayList<Cliente> clientes) {
        this.clientes = clientes;
    }

    
    
    
}

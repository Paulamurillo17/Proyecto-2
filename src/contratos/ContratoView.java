package contratos;

import espacios.TipoEspacio;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modeloCliente.Cliente;
import modeloServicios.Servicio;

public class ContratoView extends javax.swing.JFrame {

    private ContratoController controller;
    private ArrayList<Servicio> serviciosDisponibles;
    private DefaultTableModel modeloTabla;

    public ContratoView() {
        initComponents();
        setLocationRelativeTo(null);
    }

    public ContratoView(ContratoController controller) {
        this();
        this.controller = controller;
        prepararVentana();
    }

    private void prepararVentana() {
        cmbTipoEspacio.removeAllItems();
        for (TipoEspacio tipo : TipoEspacio.values()) {
            cmbTipoEspacio.addItem(tipo.name());
        }
        cmbEstadoFiltro.removeAllItems();
        cmbEstadoFiltro.addItem("TODOS");
        for (EstadeContrato estado : EstadeContrato.values()) {
            cmbEstadoFiltro.addItem(estado.name());
        }
        serviciosDisponibles = controller.obtenerServicios();
        DefaultListModel<String> modeloServicios = new DefaultListModel<String>();
        for (Servicio servicio : serviciosDisponibles) {
            modeloServicios.addElement(servicio.getCodigo() + " - " + servicio.getNombre() + " - ₡" + servicio.getPrecio());
        }
        lstServicios.setModel(modeloServicios);
        String[] columnas = {"Número", "Cliente", "Espacio", "Fecha inicial", "Fecha final", "Estado", "Total"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tblContratos.setModel(modeloTabla);
        tblContratos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        actualizarTabla();
    }

    private ArrayList<Servicio> obtenerServiciosSeleccionados() {
        ArrayList<Servicio> seleccionados = new ArrayList<Servicio>();
        int[] indices = lstServicios.getSelectedIndices();
        for (int indice : indices) {
            seleccionados.add(serviciosDisponibles.get(indice));
        }
        return seleccionados;
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Contrato contrato : controller.getContratos()) {
            Object[] fila = {contrato.getNumeroContrato(), contrato.getCliente().getNombre() + " " + contrato.getCliente().getApellidos(), contrato.getEspacio().getNumero(), contrato.getFechaInicio(), contrato.getFechaFinal(), contrato.getEstado(), contrato.getTotal()};
            modeloTabla.addRow(fila);
        }
    }

    private void limpiarFormulario() {
        txtIdentificacion.setText("");
        txtCliente.setText("");
        txtFechaInicio.setText("");
        txtFechaFinal.setText("");
        txtSubtotal.setText("");
        txtImpuestos.setText("");
        txtTotal.setText("");
        lstServicios.clearSelection();
        if (cmbTipoEspacio.getItemCount() > 0) {
            cmbTipoEspacio.setSelectedIndex(0);
        }
        txtIdentificacion.requestFocus();
    }

    private void mostrarResultados(ArrayList<Contrato> resultados) {
        modeloTabla.setRowCount(0);
        for (Contrato contrato : resultados) {
            Object[] fila = {contrato.getNumeroContrato(), contrato.getCliente().getNombre() + " " + contrato.getCliente().getApellidos(), contrato.getEspacio().getNumero(), contrato.getFechaInicio(), contrato.getFechaFinal(), contrato.getEstado(), contrato.getTotal()};
            modeloTabla.addRow(fila);
        }
    }

    private int obtenerNumeroSeleccionado() throws ExcepcionContrato {
        int fila = tblContratos.getSelectedRow();
        if (fila == -1) {
            throw new ExcepcionContrato("Debe seleccionar un contrato en la tabla.");
        }
        return Integer.parseInt(tblContratos.getValueAt(fila, 0).toString());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabContratos = new javax.swing.JTabbedPane();
        pnlCrear = new javax.swing.JPanel();
        lblIdentificacion = new javax.swing.JLabel();
        txtIdentificacion = new javax.swing.JTextField();
        btnBuscarCliente = new javax.swing.JButton();
        lblCliente = new javax.swing.JLabel();
        txtCliente = new javax.swing.JTextField();
        lblTipoEspacio = new javax.swing.JLabel();
        cmbTipoEspacio = new javax.swing.JComboBox<>();
        lblFechaInicio = new javax.swing.JLabel();
        txtFechaInicio = new javax.swing.JTextField();
        lblFechaFinal = new javax.swing.JLabel();
        txtFechaFinal = new javax.swing.JTextField();
        lblServicios = new javax.swing.JLabel();
        scrServicios = new javax.swing.JScrollPane();
        lstServicios = new javax.swing.JList<>();
        lblSubtotal = new javax.swing.JLabel();
        txtSubtotal = new javax.swing.JTextField();
        lblImpuestos = new javax.swing.JLabel();
        txtImpuestos = new javax.swing.JTextField();
        lblTotal = new javax.swing.JLabel();
        txtTotal = new javax.swing.JTextField();
        btnCrearContrato = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();
        pnlConsultar = new javax.swing.JPanel();
        lblNumeroFiltro = new javax.swing.JLabel();
        txtNumeroFiltro = new javax.swing.JTextField();
        lblClienteFiltro = new javax.swing.JLabel();
        txtClienteFiltro = new javax.swing.JTextField();
        lblEspacioFiltro = new javax.swing.JLabel();
        txtEspacioFiltro = new javax.swing.JTextField();
        lblFechaFiltro = new javax.swing.JLabel();
        txtFechaFiltro = new javax.swing.JTextField();
        lblEstadoFiltro = new javax.swing.JLabel();
        cmbEstadoFiltro = new javax.swing.JComboBox<>();
        btnBuscarContratos = new javax.swing.JButton();
        btnMostrarTodos = new javax.swing.JButton();
        scrContratos = new javax.swing.JScrollPane();
        tblContratos = new javax.swing.JTable();
        btnActivarContrato = new javax.swing.JButton();
        btnFinalizarContrato = new javax.swing.JButton();
        btnCancelarContrato = new javax.swing.JButton();
        btnCerrarConsulta = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de contratos");
        setResizable(false);

        pnlCrear.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 18, 18, 18));

        lblIdentificacion.setText("Identificación del cliente:");

        btnBuscarCliente.setText("Buscar cliente");
        btnBuscarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarClienteActionPerformed(evt);
            }
        });

        lblCliente.setText("Cliente:");

        txtCliente.setEditable(false);

        lblTipoEspacio.setText("Tipo de espacio:");

        cmbTipoEspacio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1" }));

        lblFechaInicio.setText("Fecha inicial (AAAA-MM-DD):");

        lblFechaFinal.setText("Fecha final (AAAA-MM-DD):");

        lblServicios.setText("Servicios adicionales:");

        lstServicios.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        scrServicios.setViewportView(lstServicios);

        lblSubtotal.setText("Subtotal:");

        txtSubtotal.setEditable(false);

        lblImpuestos.setText("Impuestos:");

        txtImpuestos.setEditable(false);

        lblTotal.setText("Total:");

        txtTotal.setEditable(false);

        btnCrearContrato.setText("Crear contrato");
        btnCrearContrato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearContratoActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnCerrar.setText("Cerrar");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlCrearLayout = new javax.swing.GroupLayout(pnlCrear);
        pnlCrear.setLayout(pnlCrearLayout);
        pnlCrearLayout.setHorizontalGroup(
            pnlCrearLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCrearLayout.createSequentialGroup()
                .addGroup(pnlCrearLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblIdentificacion)
                    .addComponent(lblCliente)
                    .addComponent(lblTipoEspacio)
                    .addComponent(lblFechaInicio)
                    .addComponent(lblFechaFinal)
                    .addComponent(lblServicios)
                    .addComponent(scrServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(pnlCrearLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnBuscarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlCrearLayout.createSequentialGroup()
                        .addGroup(pnlCrearLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblSubtotal)
                            .addComponent(lblImpuestos)
                            .addComponent(lblTotal))
                        .addGap(12, 12, 12)
                        .addGroup(pnlCrearLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtSubtotal, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtImpuestos, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(75, Short.MAX_VALUE))
            .addGroup(pnlCrearLayout.createSequentialGroup()
                .addGroup(pnlCrearLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtIdentificacion, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbTipoEspacio, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFechaFinal, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(pnlCrearLayout.createSequentialGroup()
                .addComponent(btnCrearContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlCrearLayout.setVerticalGroup(
            pnlCrearLayout.createSequentialGroup()
            .addGroup(pnlCrearLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(pnlCrearLayout.createSequentialGroup()
                    .addComponent(lblIdentificacion)
                    .addGap(5, 5, 5)
                    .addComponent(txtIdentificacion, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(btnBuscarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(12, 12, 12)
            .addComponent(lblCliente)
            .addGap(5, 5, 5)
            .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(12, 12, 12)
            .addComponent(lblTipoEspacio)
            .addGap(5, 5, 5)
            .addComponent(cmbTipoEspacio, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(12, 12, 12)
            .addComponent(lblFechaInicio)
            .addGap(5, 5, 5)
            .addComponent(txtFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(12, 12, 12)
            .addComponent(lblFechaFinal)
            .addGap(5, 5, 5)
            .addComponent(txtFechaFinal, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(14, 14, 14)
            .addComponent(lblServicios)
            .addGap(5, 5, 5)
            .addGroup(pnlCrearLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(scrServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(pnlCrearLayout.createSequentialGroup()
                    .addGroup(pnlCrearLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblSubtotal)
                        .addComponent(txtSubtotal, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(pnlCrearLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblImpuestos)
                        .addComponent(txtImpuestos, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(pnlCrearLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblTotal)
                        .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))))
            .addGap(20, 20, 20)
            .addGroup(pnlCrearLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnCrearContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(20, Short.MAX_VALUE)
        );

        tabContratos.addTab("Crear contratos", pnlCrear);

        pnlConsultar.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 18, 18, 18));

        lblNumeroFiltro.setText("Número:");
        lblClienteFiltro.setText("Cliente:");
        lblEspacioFiltro.setText("Espacio:");
        lblFechaFiltro.setText("Fecha (AAAA-MM-DD):");
        lblEstadoFiltro.setText("Estado:");

        cmbEstadoFiltro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TODOS" }));

        btnBuscarContratos.setText("Buscar");
        btnBuscarContratos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarContratosActionPerformed(evt);
            }
        });

        btnMostrarTodos.setText("Mostrar todos");
        btnMostrarTodos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMostrarTodosActionPerformed(evt);
            }
        });

        tblContratos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"Número", "Cliente", "Espacio", "Fecha inicial", "Fecha final", "Estado", "Total"}
        ));
        scrContratos.setViewportView(tblContratos);

        btnActivarContrato.setText("Activar");
        btnActivarContrato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActivarContratoActionPerformed(evt);
            }
        });

        btnFinalizarContrato.setText("Finalizar");
        btnFinalizarContrato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalizarContratoActionPerformed(evt);
            }
        });

        btnCancelarContrato.setText("Cancelar");
        btnCancelarContrato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarContratoActionPerformed(evt);
            }
        });

        btnCerrarConsulta.setText("Cerrar");
        btnCerrarConsulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarConsultaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlConsultarLayout = new javax.swing.GroupLayout(pnlConsultar);
        pnlConsultar.setLayout(pnlConsultarLayout);
        pnlConsultarLayout.setHorizontalGroup(
            pnlConsultarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConsultarLayout.createSequentialGroup()
                .addGroup(pnlConsultarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNumeroFiltro)
                    .addComponent(txtNumeroFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblClienteFiltro)
                    .addComponent(txtClienteFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEspacioFiltro)
                    .addComponent(txtEspacioFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFechaFiltro)
                    .addComponent(txtFechaFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEstadoFiltro)
                    .addComponent(cmbEstadoFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlConsultarLayout.createSequentialGroup()
                        .addComponent(btnBuscarContratos, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnMostrarTodos, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(scrContratos, javax.swing.GroupLayout.PREFERRED_SIZE, 680, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlConsultarLayout.createSequentialGroup()
                        .addComponent(btnActivarContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(btnFinalizarContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(btnCancelarContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(btnCerrarConsulta, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        pnlConsultarLayout.setVerticalGroup(
            pnlConsultarLayout.createSequentialGroup()
            .addComponent(lblNumeroFiltro)
            .addGap(4, 4, 4)
            .addComponent(txtNumeroFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(9, 9, 9)
            .addComponent(lblClienteFiltro)
            .addGap(4, 4, 4)
            .addComponent(txtClienteFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(9, 9, 9)
            .addComponent(lblEspacioFiltro)
            .addGap(4, 4, 4)
            .addComponent(txtEspacioFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(9, 9, 9)
            .addComponent(lblFechaFiltro)
            .addGap(4, 4, 4)
            .addComponent(txtFechaFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(9, 9, 9)
            .addComponent(lblEstadoFiltro)
            .addGap(4, 4, 4)
            .addComponent(cmbEstadoFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(14, 14, 14)
            .addGroup(pnlConsultarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnBuscarContratos, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnMostrarTodos, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(14, 14, 14)
            .addComponent(scrContratos, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(14, 14, 14)
            .addGroup(pnlConsultarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnActivarContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnFinalizarContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnCancelarContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnCerrarConsulta, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(20, Short.MAX_VALUE)
        );

        tabContratos.addTab("Consultar contratos", pnlConsultar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabContratos, javax.swing.GroupLayout.DEFAULT_SIZE, 745, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabContratos, javax.swing.GroupLayout.DEFAULT_SIZE, 650, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarClienteActionPerformed
        try {
            Cliente cliente = controller.validarCliente(txtIdentificacion.getText());
            txtCliente.setText(cliente.getNombre() + " " + cliente.getApellidos());
        } catch (ExcepcionContrato ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnBuscarClienteActionPerformed

    private void btnCrearContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearContratoActionPerformed
        try {
            LocalDate fechaInicio = LocalDate.parse(txtFechaInicio.getText().trim());
            LocalDate fechaFinal = LocalDate.parse(txtFechaFinal.getText().trim());
            TipoEspacio tipo = TipoEspacio.valueOf(cmbTipoEspacio.getSelectedItem().toString());
            ArrayList<Servicio> servicios = obtenerServiciosSeleccionados();
            Contrato contrato = controller.crearContrato(txtIdentificacion.getText(), tipo, fechaInicio, fechaFinal, servicios);
            txtSubtotal.setText(String.format("%.2f", contrato.getSubtotal()));
            txtImpuestos.setText(String.format("%.2f", contrato.getImpuestos()));
            txtTotal.setText(String.format("%.2f", contrato.getTotal()));
            actualizarTabla();
            JOptionPane.showMessageDialog(this, "Contrato creado correctamente.\nNúmero: " + contrato.getNumeroContrato() + "\nEspacio asignado: " + contrato.getEspacio().getNumero(), "Contrato creado", JOptionPane.INFORMATION_MESSAGE);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Las fechas deben tener el formato AAAA-MM-DD.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (ExcepcionContrato ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnCrearContratoActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void btnBuscarContratosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarContratosActionPerformed
        try {
            LocalDate fecha = null;
            if (!txtFechaFiltro.getText().trim().isEmpty()) {
                fecha = LocalDate.parse(txtFechaFiltro.getText().trim());
            }
            EstadeContrato estado = null;
            if (!cmbEstadoFiltro.getSelectedItem().toString().equals("TODOS")) {
                estado = EstadeContrato.valueOf(cmbEstadoFiltro.getSelectedItem().toString());
            }
            ArrayList<Contrato> resultados = controller.filtrarContratos(txtNumeroFiltro.getText(), txtClienteFiltro.getText(), txtEspacioFiltro.getText(), fecha, estado);
            mostrarResultados(resultados);
            if (resultados.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No se encontraron contratos.", "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "La fecha debe tener el formato AAAA-MM-DD.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (ExcepcionContrato ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnBuscarContratosActionPerformed

    private void btnMostrarTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMostrarTodosActionPerformed
        txtNumeroFiltro.setText("");
        txtClienteFiltro.setText("");
        txtEspacioFiltro.setText("");
        txtFechaFiltro.setText("");
        cmbEstadoFiltro.setSelectedIndex(0);
        actualizarTabla();
    }//GEN-LAST:event_btnMostrarTodosActionPerformed

    private void btnActivarContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActivarContratoActionPerformed
        try {
            int numeroContrato = obtenerNumeroSeleccionado();
            controller.activarContrato(numeroContrato);
            actualizarTabla();
            JOptionPane.showMessageDialog(this, "Contrato activado correctamente.", "Contrato", JOptionPane.INFORMATION_MESSAGE);
        } catch (ExcepcionContrato ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnActivarContratoActionPerformed

    private void btnFinalizarContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarContratoActionPerformed
        try {
            int numeroContrato = obtenerNumeroSeleccionado();
            controller.finalizarContrato(numeroContrato);
            actualizarTabla();
            JOptionPane.showMessageDialog(this, "Contrato finalizado correctamente.", "Contrato", JOptionPane.INFORMATION_MESSAGE);
        } catch (ExcepcionContrato ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnFinalizarContratoActionPerformed

    private void btnCancelarContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarContratoActionPerformed
        try {
            int numeroContrato = obtenerNumeroSeleccionado();
            controller.cancelarContrato(numeroContrato);
            actualizarTabla();
            JOptionPane.showMessageDialog(this, "Contrato cancelado correctamente.", "Contrato", JOptionPane.INFORMATION_MESSAGE);
        } catch (ExcepcionContrato ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnCancelarContratoActionPerformed

    private void btnCerrarConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarConsultaActionPerformed
        dispose();
    }//GEN-LAST:event_btnCerrarConsultaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActivarContrato;
    private javax.swing.JButton btnBuscarCliente;
    private javax.swing.JButton btnBuscarContratos;
    private javax.swing.JButton btnCancelarContrato;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnCerrarConsulta;
    private javax.swing.JButton btnCrearContrato;
    private javax.swing.JButton btnFinalizarContrato;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnMostrarTodos;
    private javax.swing.JComboBox<String> cmbEstadoFiltro;
    private javax.swing.JComboBox<String> cmbTipoEspacio;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblClienteFiltro;
    private javax.swing.JLabel lblEspacioFiltro;
    private javax.swing.JLabel lblEstadoFiltro;
    private javax.swing.JLabel lblFechaFiltro;
    private javax.swing.JLabel lblFechaFinal;
    private javax.swing.JLabel lblFechaInicio;
    private javax.swing.JLabel lblIdentificacion;
    private javax.swing.JLabel lblImpuestos;
    private javax.swing.JLabel lblNumeroFiltro;
    private javax.swing.JLabel lblServicios;
    private javax.swing.JLabel lblSubtotal;
    private javax.swing.JLabel lblTipoEspacio;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JList<String> lstServicios;
    private javax.swing.JPanel pnlConsultar;
    private javax.swing.JPanel pnlCrear;
    private javax.swing.JScrollPane scrContratos;
    private javax.swing.JScrollPane scrServicios;
    private javax.swing.JTabbedPane tabContratos;
    private javax.swing.JTable tblContratos;
    private javax.swing.JTextField txtCliente;
    private javax.swing.JTextField txtClienteFiltro;
    private javax.swing.JTextField txtEspacioFiltro;
    private javax.swing.JTextField txtFechaFiltro;
    private javax.swing.JTextField txtFechaFinal;
    private javax.swing.JTextField txtFechaInicio;
    private javax.swing.JTextField txtIdentificacion;
    private javax.swing.JTextField txtImpuestos;
    private javax.swing.JTextField txtNumeroFiltro;
    private javax.swing.JTextField txtSubtotal;
    private javax.swing.JTextField txtTotal;
    // End of variables declaration//GEN-END:variables
}


package vista.panels;

import vista.dialogs.DlgSeleccionarClienteEmergente;
import vista.dialogs.DlgConfirmarFinAlquilerEmergente;
import controlador.ControladorAlquiler;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import java.util.*;
import javax.swing.ImageIcon;
import javax.swing.table.DefaultTableModel;
import modelo.Alquiler;
import modelo.dto.AlquilerResumenDTO;
import modelo.Cliente;
import modelo.Maquina;
import utilitario.ErrorBaseDatosException;
public class PnlAlquiler extends javax.swing.JPanel {

    ControladorAlquiler con = new ControladorAlquiler();
    String idAlquilerSeleccionado; //PARA TERMINAR ALQUILER
    Cliente clienteSeleccionado; //PARA EL REGISTRO
    String nombreClienteSeleccionado; //PARA TERMINAR ALQUILER

    public PnlAlquiler() {
        initComponents();
        mostrarPikachu("pikachuBienvenido.png");
        recargarAlquileresActivos();
        
        //USA EN LOS ENCABEZADOS DE LA TABLA LA FUENTE QUE SE ELIGIÓ.
        tablaAlquileresActivos.getTableHeader().setFont(tablaAlquileresActivos.getFont().deriveFont(java.awt.Font.BOLD));
        tablaHistorial.getTableHeader().setFont(tablaHistorial.getFont().deriveFont(java.awt.Font.BOLD));
    }
    
    //CARGA EL cbx CON obj MAQUINA  Y RECIBE SOLO EL NOMBRE POR @Override ToString()
    public void cargarCbxMaquina(String nombreTipo){
        cbxMaquina.removeAllItems();
        try {
            for(Maquina m:con.listarMaquinasDisponibles()){
                if(nombreTipo.equals(m.getTipo().getNombre_tipo())){
                    cbxMaquina.addItem(m);
                }
            }
            
            cbxMaquina.setSelectedIndex(-1);
        } catch (ErrorBaseDatosException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de base de datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
    }
    public void actualizarPrecio(){
        Maquina m = (Maquina) cbxMaquina.getSelectedItem();
        int indice = cbxDuracion.getSelectedIndex();
        
        if(clienteSeleccionado == null || m == null || indice<=0){
            txtPrecio.setText("");
            txtVuelto.setText("");
            return;
        }
        
        int minutos;
        if(indice ==1){
            minutos = 30;
        } else {
            minutos = (indice-1)*60;
        }
        
        Alquiler a = new Alquiler();
        a.setClienteAlquiler(clienteSeleccionado);
        a.setMaquinaAlquiler(m);
        a.setDuracion(minutos);
        
        double precio = a.calcularImporte();
        txtPrecio.setText(String.format("%.2f", precio));
        actualizarVuelto();
    }
    public void actualizarVuelto(){
        txtVuelto.setText("");
        
        String textoPrecio=txtPrecio.getText().trim().replace(',','.');
        String textoMonto=txtMontoCliente.getText().trim().replace(',','.');
        
        if(textoPrecio.isEmpty()|| !textoMonto.matches("[0-9]+(\\.[0-9]{1,2})?")){
            return;
        }
        
        double precio = Double.parseDouble(textoPrecio);
        double MontoCliente = Double.parseDouble(textoMonto);
        
        if(!Double.isFinite(MontoCliente)||MontoCliente<precio){
            return;
        }
        
        double vuelto = MontoCliente - precio;
        txtVuelto.setText(String.format("%.2f", vuelto));
    }
    public void recargarAlquileresActivos(){
        try {
            con.concluirAlquileresVencidos();
            List<AlquilerResumenDTO> lista = con.listarAlquileresActivos();
            DefaultTableModel dt = (DefaultTableModel) tablaAlquileresActivos.getModel();
            dt.setRowCount(0);
            idAlquilerSeleccionado = null;
            nombreClienteSeleccionado = null;
            tablaAlquileresActivos.clearSelection();
            txtCodigoBorrar.setText("");
            
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM HH:mm");
            
            for(AlquilerResumenDTO a:lista){
                LocalDateTime inicio = a.getFecha_hora_inicio();
                LocalDateTime finPrevisto = inicio.plusMinutes(a.getDuracion());
                
                Object[] o ={
                    a.getId_alquiler(), a.getNombre_cliente(), a.getNombre_maquina(), inicio.format(formato),
                    finPrevisto.format(formato), String.format("%.2f", a.getImporte_pagado())
                };
                dt.addRow(o);
            }
            
            recargarAlquileres();
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(),"Error de base de datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
    }
    public void recargarAlquileres(){
        try {
            List<AlquilerResumenDTO> lista = con.listarAlquileresHistoricos();
            DefaultTableModel dt = (DefaultTableModel) tablaHistorial.getModel();
            dt.setRowCount(0);
            
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            
            for (AlquilerResumenDTO a : lista) {
                LocalDateTime inicio = a.getFecha_hora_inicio();
                LocalDateTime finPrevisto = inicio.plusMinutes(a.getDuracion());

                Object[] fila = {
                    a.getId_alquiler(), a.getNombre_cliente(), a.getNombre_maquina(),
                    inicio.format(formato), finPrevisto.format(formato), 
                    String.format("%.2f", a.getImporte_pagado()), a.getEstado_alquiler()
                };
                dt.addRow(fila);
            }
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error en la base de datos",JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
    }
    public void mostrarPikachu(String archivo){
        String ruta ="/imagenes/" + archivo;
        lblFotoAlquiler.setIcon(new ImageIcon(PnlAlquiler.class.getResource(ruta)));
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        tabAlquiler = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        pnlSeleccionCliente = new javax.swing.JPanel();
        lblDniCliente = new javax.swing.JLabel();
        lblNumeroCliente = new javax.swing.JLabel();
        lblNombreCliente = new javax.swing.JLabel();
        lblNametagCliente = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        rbComputadora = new javax.swing.JRadioButton();
        rbConsola = new javax.swing.JRadioButton();
        jLabel4 = new javax.swing.JLabel();
        cbxMaquina = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        cbxDuracion = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtMontoCliente = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtVuelto = new javax.swing.JTextField();
        btnConfirmarPago = new javax.swing.JButton();
        lblFotoAlquiler = new javax.swing.JLabel();
        btnLimpiar = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaAlquileresActivos = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();
        txtCodigoBorrar = new javax.swing.JTextField();
        btnTerminarAlquiler = new javax.swing.JButton();
        btnRecargarAlquileresActivos = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaHistorial = new javax.swing.JTable();
        btnRecargarHistorial = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();

        tabAlquiler.setBackground(new java.awt.Color(32, 48, 64));
        tabAlquiler.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        jPanel1.setBackground(new java.awt.Color(70, 105, 140));

        pnlSeleccionCliente.setBackground(new java.awt.Color(32, 48, 64));
        pnlSeleccionCliente.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        pnlSeleccionCliente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pnlSeleccionClienteMouseClicked(evt);
            }
        });

        lblDniCliente.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblDniCliente.setText("DNI:");

        lblNumeroCliente.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblNumeroCliente.setText("Teléfono:");

        lblNombreCliente.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblNombreCliente.setText("Nombre:");

        lblNametagCliente.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblNametagCliente.setText("Nametag:");

        javax.swing.GroupLayout pnlSeleccionClienteLayout = new javax.swing.GroupLayout(pnlSeleccionCliente);
        pnlSeleccionCliente.setLayout(pnlSeleccionClienteLayout);
        pnlSeleccionClienteLayout.setHorizontalGroup(
            pnlSeleccionClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSeleccionClienteLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(pnlSeleccionClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDniCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblNombreCliente, javax.swing.GroupLayout.DEFAULT_SIZE, 235, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(pnlSeleccionClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblNumeroCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblNametagCliente, javax.swing.GroupLayout.DEFAULT_SIZE, 203, Short.MAX_VALUE))
                .addGap(19, 19, 19))
        );
        pnlSeleccionClienteLayout.setVerticalGroup(
            pnlSeleccionClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSeleccionClienteLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(pnlSeleccionClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDniCliente)
                    .addComponent(lblNumeroCliente))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addGroup(pnlSeleccionClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombreCliente)
                    .addComponent(lblNametagCliente))
                .addGap(19, 19, 19))
        );

        jLabel2.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel2.setText("Seleccionar cliente:");

        jLabel3.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel3.setText("Tipo de máquina:");

        buttonGroup1.add(rbComputadora);
        rbComputadora.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        rbComputadora.setText("Computadora");
        rbComputadora.addActionListener(this::rbComputadoraActionPerformed);

        buttonGroup1.add(rbConsola);
        rbConsola.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        rbConsola.setText("Consola");
        rbConsola.addActionListener(this::rbConsolaActionPerformed);

        jLabel4.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel4.setText("Máquina:");

        cbxMaquina.setBackground(new java.awt.Color(32, 48, 64));
        cbxMaquina.setFont(new java.awt.Font("Dubai", 1, 14)); // NOI18N
        cbxMaquina.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        cbxMaquina.addActionListener(this::cbxMaquinaActionPerformed);

        jLabel5.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel5.setText("Duración:");

        cbxDuracion.setBackground(new java.awt.Color(32, 48, 64));
        cbxDuracion.setFont(new java.awt.Font("Dubai", 1, 14)); // NOI18N
        cbxDuracion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Elegir", "30 minutos", "1 hora", "2 horas", "3 horas", "4 horas", "5 horas", "6 horas", "7 horas", "8 horas" }));
        cbxDuracion.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        cbxDuracion.addActionListener(this::cbxDuracionActionPerformed);

        jLabel6.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel6.setText("Precio:");

        txtPrecio.setEditable(false);
        txtPrecio.setBackground(new java.awt.Color(32, 48, 64));
        txtPrecio.setFont(new java.awt.Font("Dubai", 1, 14)); // NOI18N
        txtPrecio.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        jLabel7.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel7.setText("Monto Cliente:");

        txtMontoCliente.setBackground(new java.awt.Color(32, 48, 64));
        txtMontoCliente.setFont(new java.awt.Font("Dubai", 1, 14)); // NOI18N
        txtMontoCliente.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        txtMontoCliente.addActionListener(this::txtMontoClienteActionPerformed);

        jLabel8.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel8.setText("Vuelto:");

        txtVuelto.setEditable(false);
        txtVuelto.setBackground(new java.awt.Color(32, 48, 64));
        txtVuelto.setFont(new java.awt.Font("Dubai", 1, 14)); // NOI18N
        txtVuelto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        btnConfirmarPago.setBackground(new java.awt.Color(63, 130, 196));
        btnConfirmarPago.setFont(new java.awt.Font("Dubai", 1, 14)); // NOI18N
        btnConfirmarPago.setText("Confirmar pago");
        btnConfirmarPago.addActionListener(this::btnConfirmarPagoActionPerformed);

        lblFotoAlquiler.setIcon(new javax.swing.ImageIcon("C:\\Users\\Joaqu\\OneDrive\\Documentos\\Programación\\ProyectoPOO-Gamecenter\\ProyectoGameCenter\\src\\main\\resources\\imagenes\\pikachuBienvenido.png")); // NOI18N

        btnLimpiar.setIcon(new javax.swing.ImageIcon("C:\\Users\\Joaqu\\OneDrive\\Documentos\\Programación\\ProyectoPOO-Gamecenter\\ProyectoGameCenter\\src\\main\\resources\\imagenes\\basura.png")); // NOI18N
        btnLimpiar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        jLabel12.setFont(new java.awt.Font("Dubai", 1, 40)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("Nuevo alquiler");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jLabel12)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(80, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(63, 63, 63)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnlSeleccionCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(rbComputadora)
                                .addGap(187, 187, 187)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(btnConfirmarPago)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(lblFotoAlquiler)))))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(rbConsola)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel8)
                                .addComponent(jLabel7)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel5)
                                        .addComponent(jLabel6))))
                            .addGap(99, 99, 99)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtPrecio)
                                .addComponent(txtMontoCliente)
                                .addComponent(txtVuelto)
                                .addComponent(cbxDuracion, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cbxMaquina, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(pnlSeleccionCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(91, 91, 91)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rbComputadora)
                            .addComponent(rbConsola)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbxMaquina, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(cbxDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txtMontoCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(lblFotoAlquiler, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel8)
                        .addComponent(txtVuelto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnConfirmarPago, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(58, Short.MAX_VALUE))
        );

        tabAlquiler.addTab("Nuevo", jPanel1);

        jPanel2.setBackground(new java.awt.Color(70, 105, 140));

        tablaAlquileresActivos.setBackground(new java.awt.Color(32, 48, 64));
        tablaAlquileresActivos.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        tablaAlquileresActivos.setForeground(new java.awt.Color(255, 255, 255));
        tablaAlquileresActivos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Cliente", "Máquina", "Inicio", "Fin previsto", "Importe (S/)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaAlquileresActivos.setShowHorizontalLines(true);
        tablaAlquileresActivos.setShowVerticalLines(true);
        tablaAlquileresActivos.getTableHeader().setReorderingAllowed(false);
        tablaAlquileresActivos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaAlquileresActivosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablaAlquileresActivos);

        jLabel10.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel10.setText("Codigo");

        txtCodigoBorrar.setEditable(false);
        txtCodigoBorrar.setBackground(new java.awt.Color(32, 48, 64));
        txtCodigoBorrar.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        txtCodigoBorrar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        btnTerminarAlquiler.setBackground(new java.awt.Color(63, 130, 196));
        btnTerminarAlquiler.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnTerminarAlquiler.setText("Terminar alquiler");
        btnTerminarAlquiler.addActionListener(this::btnTerminarAlquilerActionPerformed);

        btnRecargarAlquileresActivos.setBackground(new java.awt.Color(63, 130, 196));
        btnRecargarAlquileresActivos.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnRecargarAlquileresActivos.setText("Actualizar");
        btnRecargarAlquileresActivos.addActionListener(this::btnRecargarAlquileresActivosActionPerformed);

        jLabel9.setFont(new java.awt.Font("Dubai", 1, 40)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("Alquileres activos");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel10)
                        .addGap(18, 18, 18)
                        .addComponent(txtCodigoBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnTerminarAlquiler))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 780, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnRecargarAlquileresActivos)))))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(btnRecargarAlquileresActivos, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 339, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTerminarAlquiler)
                    .addComponent(txtCodigoBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addContainerGap(93, Short.MAX_VALUE))
        );

        tabAlquiler.addTab("Activos", jPanel2);

        jPanel3.setBackground(new java.awt.Color(70, 105, 140));

        tablaHistorial.setBackground(new java.awt.Color(32, 48, 64));
        tablaHistorial.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        tablaHistorial.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Cliente", "Máquina", "Inicio", "Fin previsto", "Importe (S/)", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaHistorial.setShowHorizontalLines(true);
        tablaHistorial.setShowVerticalLines(true);
        tablaHistorial.getTableHeader().setReorderingAllowed(false);
        jScrollPane2.setViewportView(tablaHistorial);

        btnRecargarHistorial.setBackground(new java.awt.Color(63, 130, 196));
        btnRecargarHistorial.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnRecargarHistorial.setText("Actualizar");
        btnRecargarHistorial.setPreferredSize(new java.awt.Dimension(36, 36));
        btnRecargarHistorial.addActionListener(this::btnRecargarHistorialActionPerformed);

        jLabel11.setFont(new java.awt.Font("Dubai", 1, 40)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("Historial de alquileres");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(40, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnRecargarHistorial, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 780, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(btnRecargarHistorial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 414, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(78, Short.MAX_VALUE))
        );

        tabAlquiler.addTab("Historial", jPanel3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabAlquiler)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabAlquiler)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tablaAlquileresActivosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaAlquileresActivosMouseClicked
        int fila = tablaAlquileresActivos.getSelectedRow(); 
        if (fila<0){
            txtCodigoBorrar.setText("");
            return;
        }
        
        idAlquilerSeleccionado = (String) tablaAlquileresActivos.getValueAt(fila, 0);
        nombreClienteSeleccionado = (String) tablaAlquileresActivos.getValueAt(fila, 1);
        txtCodigoBorrar.setText(idAlquilerSeleccionado);
    }//GEN-LAST:event_tablaAlquileresActivosMouseClicked

    private void btnRecargarAlquileresActivosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRecargarAlquileresActivosActionPerformed
        recargarAlquileresActivos();
    }//GEN-LAST:event_btnRecargarAlquileresActivosActionPerformed

    private void btnTerminarAlquilerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTerminarAlquilerActionPerformed
        if(idAlquilerSeleccionado==null){
            JOptionPane.showMessageDialog(this,"Haz clic en el alquiler que desees terminar.", "Selecciona un alquiler", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String codigo = idAlquilerSeleccionado;
        String nombreCliente = nombreClienteSeleccionado;
        
        //SE LLAMA AL JDIALOG "DlgConfirmarFinAlquilerEmergente", PASANDO nombreAlquiler COMO String
        java.awt.Frame ventana = JOptionPane.getFrameForComponent(this);
        DlgConfirmarFinAlquilerEmergente dialog = new DlgConfirmarFinAlquilerEmergente(ventana, true);
        
        dialog.mostrarAlquiler(nombreCliente);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
        
        if(!dialog.isConfirmado()){
            return;
        }
        
        try {
            con.terminarAlquiler(codigo);
            
            recargarAlquileresActivos();
            JOptionPane.showMessageDialog(this,"Se concluyó el alquiler "+ codigo +".", "Alquiler concluido", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Alquiler no disponible", JOptionPane.WARNING_MESSAGE); ex.printStackTrace();
            recargarAlquileresActivos();
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de base de datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
    }//GEN-LAST:event_btnTerminarAlquilerActionPerformed

    private void btnRecargarHistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRecargarHistorialActionPerformed
        recargarAlquileres();
    }//GEN-LAST:event_btnRecargarHistorialActionPerformed

    private void btnConfirmarPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarPagoActionPerformed
        if(clienteSeleccionado==null){
            mostrarPikachu("pikachuVerifica.png");
            JOptionPane.showMessageDialog(this, "Selecciona un cliente", "Error de selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Maquina m = (Maquina) cbxMaquina.getSelectedItem();
        int indice = cbxDuracion.getSelectedIndex();

        if(m == null|| indice <= 0 ){
            mostrarPikachu("pikachuVerifica.png");
            JOptionPane.showMessageDialog(this, "Seleciona una máquina y la duración", "Error de selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        actualizarPrecio();

        if(txtVuelto.getText().isEmpty()){
            mostrarPikachu("pikachuVerifica.png");
            JOptionPane.showMessageDialog(this, "Ingresa un monto que cubra el precio del alquiler.", "Pago pendiente", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int minutos;
        if(indice==1){
            minutos = 30;
        } else {
            minutos = (indice -1)*60;
        }

        try {
            Alquiler a = new Alquiler();
            a.setClienteAlquiler(clienteSeleccionado);
            a.setMaquinaAlquiler(m);
            a.setDuracion(minutos);
            a.setFecha_hora_inicio(LocalDateTime.now());
            a.setImporte_pagado(a.calcularImporte());
            con.registrarAlquiler(a);
            mostrarPikachu("pikachuRegistro.png");
            
            JOptionPane.showMessageDialog(this, "Alquiler registrado. Vuelto S/ " + txtVuelto.getText(), "Operación exitosa", JOptionPane.INFORMATION_MESSAGE);
            recargarAlquileresActivos();
            clienteSeleccionado = null;
            lblDniCliente.setText("DNI:");
            lblNombreCliente.setText("Nombre:");
            lblNumeroCliente.setText("Teléfono:");
            lblNametagCliente.setText("Nametag:");
            txtMontoCliente.setText("");
            cbxDuracion.setSelectedIndex(0);
            buttonGroup1.clearSelection();
            cbxMaquina.removeAllItems();
            
        } catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Datos inválidos", JOptionPane.WARNING_MESSAGE); ex.printStackTrace();
            mostrarPikachu("pikachuVerifica.png");
        } catch (IllegalStateException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Maquina no disponible", JOptionPane.WARNING_MESSAGE);
            mostrarPikachu("pikachuVerifica.png");
            cargarCbxMaquina(m.getTipo().getNombre_tipo()); ex.printStackTrace();
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
    }//GEN-LAST:event_btnConfirmarPagoActionPerformed

    private void txtMontoClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMontoClienteActionPerformed
        actualizarVuelto();
    }//GEN-LAST:event_txtMontoClienteActionPerformed

    private void cbxDuracionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxDuracionActionPerformed
        actualizarPrecio();
    }//GEN-LAST:event_cbxDuracionActionPerformed

    private void cbxMaquinaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxMaquinaActionPerformed
        actualizarPrecio();
    }//GEN-LAST:event_cbxMaquinaActionPerformed

    private void rbConsolaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbConsolaActionPerformed
        cargarCbxMaquina("Consola");
    }//GEN-LAST:event_rbConsolaActionPerformed

    private void rbComputadoraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbComputadoraActionPerformed
        cargarCbxMaquina("Computadora");
    }//GEN-LAST:event_rbComputadoraActionPerformed

    private void pnlSeleccionClienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlSeleccionClienteMouseClicked
        //SE LLAMA AL JDIALOG "DlgSeleccionarClienteEmergente"
        java.awt.Frame ventana = JOptionPane.getFrameForComponent(this);
        DlgSeleccionarClienteEmergente dialog = new DlgSeleccionarClienteEmergente(ventana, true);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        Cliente elegido = dialog.getClienteSeleccionado();
        if(elegido ==null ){
            return;
        }

        clienteSeleccionado = elegido;
        actualizarPrecio();
        lblDniCliente.setText("DNI: "+elegido.getDni());
        lblNombreCliente.setText("Nombre: "+elegido.getNombre());
        lblNumeroCliente.setText("Teléfono: "+elegido.getTelefono());
        lblNametagCliente.setText("Nametag: "+elegido.getNametag());
        mostrarPikachu("pikachuBienvenido.png");
    }//GEN-LAST:event_pnlSeleccionClienteMouseClicked

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        clienteSeleccionado = null;
        lblDniCliente.setText("DNI: ");
        lblNombreCliente.setText("Nombre: ");
        lblNumeroCliente.setText("Telefono: ");
        lblNametagCliente.setText("Nametag: ");
        
        buttonGroup1.clearSelection();
        cbxMaquina.removeAllItems();
        cbxDuracion.setSelectedIndex(0);
        
        txtPrecio.setText("");
        txtMontoCliente.setText("");
        txtVuelto.setText("");
        mostrarPikachu("PikachuBienvenido.png");
    }//GEN-LAST:event_btnLimpiarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConfirmarPago;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRecargarAlquileresActivos;
    private javax.swing.JButton btnRecargarHistorial;
    private javax.swing.JButton btnTerminarAlquiler;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cbxDuracion;
    private javax.swing.JComboBox<modelo.Maquina> cbxMaquina;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblDniCliente;
    private javax.swing.JLabel lblFotoAlquiler;
    private javax.swing.JLabel lblNametagCliente;
    private javax.swing.JLabel lblNombreCliente;
    private javax.swing.JLabel lblNumeroCliente;
    private javax.swing.JPanel pnlSeleccionCliente;
    private javax.swing.JRadioButton rbComputadora;
    private javax.swing.JRadioButton rbConsola;
    private javax.swing.JTabbedPane tabAlquiler;
    private javax.swing.JTable tablaAlquileresActivos;
    private javax.swing.JTable tablaHistorial;
    private javax.swing.JTextField txtCodigoBorrar;
    private javax.swing.JTextField txtMontoCliente;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextField txtVuelto;
    // End of variables declaration//GEN-END:variables
}

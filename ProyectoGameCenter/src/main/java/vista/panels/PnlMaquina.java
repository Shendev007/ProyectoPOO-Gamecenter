
package vista.panels;

import controlador.ControladorMaquina;
import modelo.TipoMaquina;
import modelo.Maquina;
import utilitario.ErrorBaseDatosException;
import javax.swing.JOptionPane;
import java.util.*;
import javax.swing.table.DefaultTableModel;

public class PnlMaquina extends javax.swing.JPanel {
    
    ControladorMaquina con = new ControladorMaquina();
    String idMaquinaSeleccionada;
    TipoMaquina tipoComputadora;
    TipoMaquina tipoConsola;

    public PnlMaquina() {
        initComponents();
        recargarMaquinas();
        cargarTarifas();
        
        //USA EN LOS ENCABEZADOS DE LA TABLA LA FUENTE QUE SE ELIGIÓ.
        tablaMaquinas.getTableHeader().setFont(tablaMaquinas.getFont().deriveFont(java.awt.Font.BOLD));
    }
    
    public void recargarMaquinas(){
        try {
            List<Maquina> lista = con.listarMaquina();
            idMaquinaSeleccionada=null;
            DefaultTableModel dt = (DefaultTableModel) tablaMaquinas.getModel();
            dt.setRowCount(0);  
            
            for(Maquina m:lista){
                Object[] o = {
                    m.getId_maquina(), m.getNombre_maquina(), m.getTipo().getNombre_tipo(), m.getEstado_maquina()
                };
                dt.addRow(o);
            }
            
            txtNombreNuevo.setText("");
            buttonGroup1.clearSelection();
            cbxEstadoNuevo.setSelectedIndex(0);
            tablaMaquinas.clearSelection();
            lblMaquinaCod.setText("Máquina: ");
            txtNombreModificar.setText("");
            cbxEstadoModificar.setSelectedIndex(0);
            
        } catch (ErrorBaseDatosException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de base de datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
    }
    public void cargarTarifas(){
        try {
            for(TipoMaquina x:con.listarTipoMaquina()){
                String tarifa = String.format("Tarifa actual: "+"S/ %.2f", x.getTarifa_hora());
                
                if("Computadora".equals(x.getNombre_tipo())){
                    tipoComputadora=x;
                    lblTarifaComputadora.setText(tarifa);
                } else if ("Consola".equals(x.getNombre_tipo())){
                    tipoConsola=x;
                    lblTarifaConsola.setText(tarifa);
                }
            }
            
        } catch (ErrorBaseDatosException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de base de datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jFileChooser1 = new javax.swing.JFileChooser();
        tabMaquina = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtNombreNuevo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        rbComputadora = new javax.swing.JRadioButton();
        rbConsola = new javax.swing.JRadioButton();
        jLabel4 = new javax.swing.JLabel();
        cbxEstadoNuevo = new javax.swing.JComboBox<>();
        btnGrabar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaMaquinas = new javax.swing.JTable();
        lblMaquinaCod = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtNombreModificar = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        cbxEstadoModificar = new javax.swing.JComboBox<>();
        btnGuardarCambios = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        lblClienteCod1 = new javax.swing.JLabel();
        lblClienteCod2 = new javax.swing.JLabel();
        lblTarifaComputadora = new javax.swing.JLabel();
        lblClienteCod4 = new javax.swing.JLabel();
        lblTarifaConsola = new javax.swing.JLabel();
        lblClienteCod6 = new javax.swing.JLabel();
        txtTarifaComputadoraNueva = new javax.swing.JTextField();
        txtTarifaConsolaNueva = new javax.swing.JTextField();
        btnComputadoraActualizar = new javax.swing.JButton();
        btnConsolaActualizar = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        lblComputadoraFoto = new javax.swing.JLabel();
        lblConsolaFoto = new javax.swing.JLabel();

        tabMaquina.setBackground(new java.awt.Color(52, 78, 105));

        jPanel1.setBackground(new java.awt.Color(70, 105, 140));

        jLabel2.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel2.setText("Nombre:");

        txtNombreNuevo.setBackground(new java.awt.Color(32, 48, 64));
        txtNombreNuevo.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel3.setText("Tipo:");

        buttonGroup1.add(rbComputadora);
        rbComputadora.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        rbComputadora.setText("Computadora");

        buttonGroup1.add(rbConsola);
        rbConsola.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        rbConsola.setText("Consola");

        jLabel4.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel4.setText("Estado:");

        cbxEstadoNuevo.setBackground(new java.awt.Color(32, 48, 64));
        cbxEstadoNuevo.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        cbxEstadoNuevo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Elegir", "Habilitada", "Mantenimiento", "Retirada" }));

        btnGrabar.setBackground(new java.awt.Color(32, 48, 64));
        btnGrabar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        btnGrabar.setText("GRABAR");
        btnGrabar.addActionListener(this::btnGrabarActionPerformed);

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 36)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("REGISTRAR NUEVA MÁQUINA");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(283, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(84, 84, 84)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cbxEstadoNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(rbComputadora)
                                .addGap(18, 18, 18)
                                .addComponent(rbConsola))
                            .addComponent(txtNombreNuevo)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addComponent(btnGrabar)))
                .addGap(196, 196, 196))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addComponent(jLabel1)
                .addGap(46, 46, 46)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNombreNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(rbComputadora)
                    .addComponent(rbConsola))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cbxEstadoNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(85, 85, 85)
                .addComponent(btnGrabar)
                .addContainerGap(159, Short.MAX_VALUE))
        );

        tabMaquina.addTab("Nuevo", jPanel1);

        jPanel2.setBackground(new java.awt.Color(70, 105, 140));

        tablaMaquinas.setBackground(new java.awt.Color(32, 48, 64));
        tablaMaquinas.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        tablaMaquinas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "Tipo ", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaMaquinas.setShowHorizontalLines(true);
        tablaMaquinas.setShowVerticalLines(true);
        tablaMaquinas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaMaquinasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablaMaquinas);

        lblMaquinaCod.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblMaquinaCod.setText("Maquina: ");

        jLabel10.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel10.setText("Nombre:");

        txtNombreModificar.setBackground(new java.awt.Color(32, 48, 64));
        txtNombreModificar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        jLabel11.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel11.setText("Estado:");

        cbxEstadoModificar.setBackground(new java.awt.Color(32, 48, 64));
        cbxEstadoModificar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        cbxEstadoModificar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Elegir", "Habilitada", "Mantenimiento", "Retirada" }));

        btnGuardarCambios.setBackground(new java.awt.Color(32, 48, 64));
        btnGuardarCambios.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        btnGuardarCambios.setText("GUARDAR CAMBIOS");
        btnGuardarCambios.addActionListener(this::btnGuardarCambiosActionPerformed);

        jLabel5.setFont(new java.awt.Font("Dubai", 1, 30)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("MODIFICAR");

        jLabel9.setFont(new java.awt.Font("Dubai", 1, 36)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("LISTA DE MÁQUINAS");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnGuardarCambios)
                        .addGap(328, 328, 328))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(49, 49, 49)
                                .addComponent(lblMaquinaCod))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(112, 112, 112)
                                .addComponent(jLabel10)
                                .addGap(35, 35, 35)
                                .addComponent(txtNombreModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(82, 82, 82)
                                .addComponent(jLabel11)
                                .addGap(18, 18, 18)
                                .addComponent(cbxEstadoModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(40, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 787, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(97, 97, 97)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addGap(30, 30, 30)
                .addComponent(lblMaquinaCod)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtNombreModificar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(cbxEstadoModificar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                .addComponent(btnGuardarCambios)
                .addGap(34, 34, 34))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(27, 27, 27)
                    .addComponent(jLabel9)
                    .addContainerGap(526, Short.MAX_VALUE)))
        );

        tabMaquina.addTab("Modificar", jPanel2);

        jPanel3.setBackground(new java.awt.Color(70, 105, 140));

        lblClienteCod1.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblClienteCod1.setText("COMPUTADORA");

        lblClienteCod2.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblClienteCod2.setText("CONSOLA");

        lblTarifaComputadora.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblTarifaComputadora.setText("Tarifa actual: ");

        lblClienteCod4.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblClienteCod4.setText("Tarifa nueva:");

        lblTarifaConsola.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblTarifaConsola.setText("Tarifa actual:");

        lblClienteCod6.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblClienteCod6.setText("Tarifa nueva:");

        txtTarifaComputadoraNueva.setBackground(new java.awt.Color(32, 48, 64));
        txtTarifaComputadoraNueva.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        txtTarifaConsolaNueva.setBackground(new java.awt.Color(32, 48, 64));
        txtTarifaConsolaNueva.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        btnComputadoraActualizar.setBackground(new java.awt.Color(32, 48, 64));
        btnComputadoraActualizar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        btnComputadoraActualizar.setText("Actualizar");
        btnComputadoraActualizar.addActionListener(this::btnComputadoraActualizarActionPerformed);

        btnConsolaActualizar.setBackground(new java.awt.Color(32, 48, 64));
        btnConsolaActualizar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        btnConsolaActualizar.setText("Actualizar");
        btnConsolaActualizar.addActionListener(this::btnConsolaActualizarActionPerformed);

        jLabel12.setFont(new java.awt.Font("Dubai", 1, 36)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("CAMBIAR TARIFAS DE LAS MÁQUINAS");

        lblComputadoraFoto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/computadora.png"))); // NOI18N
        lblComputadoraFoto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

        lblConsolaFoto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/consola.png"))); // NOI18N
        lblConsolaFoto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(127, 127, 127)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblTarifaComputadora, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(lblClienteCod1))
                    .addComponent(lblComputadoraFoto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(lblClienteCod2)
                        .addGap(180, 180, 180))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(lblTarifaConsola, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblConsolaFoto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(124, 124, 124))))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addComponent(lblClienteCod4)
                .addGap(18, 18, 18)
                .addComponent(txtTarifaComputadoraNueva, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(153, 153, 153)
                .addComponent(lblClienteCod6)
                .addGap(18, 18, 18)
                .addComponent(txtTarifaConsolaNueva, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(83, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(140, 140, 140)
                .addComponent(btnComputadoraActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnConsolaActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(135, 135, 135))
            .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(jLabel12)
                .addGap(29, 29, 29)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblClienteCod1)
                    .addComponent(lblClienteCod2))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblComputadoraFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblConsolaFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTarifaComputadora)
                    .addComponent(lblTarifaConsola))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblClienteCod4)
                    .addComponent(txtTarifaComputadoraNueva, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblClienteCod6)
                    .addComponent(txtTarifaConsolaNueva, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnComputadoraActualizar)
                    .addComponent(btnConsolaActualizar))
                .addContainerGap(97, Short.MAX_VALUE))
        );

        tabMaquina.addTab("Tarifa", jPanel3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabMaquina)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabMaquina)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnGrabarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGrabarActionPerformed
        try {
            Maquina m = new Maquina();
            m.setNombre_maquina(txtNombreNuevo.getText());
            
            if(cbxEstadoNuevo.getSelectedIndex()==0){
                JOptionPane.showMessageDialog(this, "Selecciona el estado de la máquina", "Error de selección", JOptionPane.WARNING_MESSAGE);
                return;
            }
            m.setEstado_maquina((String)cbxEstadoNuevo.getSelectedItem());
            
            String nombreTipo;
            if(rbComputadora.isSelected()){
                nombreTipo = "Computadora";
            } else if(rbConsola.isSelected()){
                nombreTipo = "Consola";
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona el tipo de máquina", "Error de selección", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            for(TipoMaquina x:con.listarTipoMaquina()){
                if(nombreTipo.equals(x.getNombre_tipo())){
                    m.setTipo(x);
                }
            }
            
            con.registrarMaquina(m);
            JOptionPane.showMessageDialog(this,"Máquina registrada correctamente", "Operación exitosa", JOptionPane.INFORMATION_MESSAGE);
            recargarMaquinas();
            
        } catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(),"Campo inválido",JOptionPane.WARNING_MESSAGE); ex.printStackTrace();
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de base de datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
    }//GEN-LAST:event_btnGrabarActionPerformed

    private void tablaMaquinasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaMaquinasMouseClicked
        int fila = tablaMaquinas.getSelectedRow();
        if(fila<0){
            return;
        }
        
        idMaquinaSeleccionada=(String) tablaMaquinas.getValueAt(fila,0);
        
        lblMaquinaCod.setText("Maquina: "+idMaquinaSeleccionada);
        txtNombreModificar.setText((String)tablaMaquinas.getValueAt(fila, 1));
        cbxEstadoModificar.setSelectedItem(tablaMaquinas.getValueAt(fila, 3));
    }//GEN-LAST:event_tablaMaquinasMouseClicked

    private void btnGuardarCambiosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarCambiosActionPerformed
        if(idMaquinaSeleccionada == null){
            JOptionPane.showMessageDialog(this, "Selecciona una máquina de la tabla", "Error al modificar", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            Maquina m = new Maquina();
            m.setId_maquina(idMaquinaSeleccionada);
            m.setNombre_maquina(txtNombreModificar.getText());
            
            if(cbxEstadoModificar.getSelectedIndex()==0){
                JOptionPane.showMessageDialog(this, "Selecciona el estado de la máquina", "Error de selección", JOptionPane.WARNING_MESSAGE);
                return;
            }
            m.setEstado_maquina((String)cbxEstadoModificar.getSelectedItem());
            
            con.modificarMaquina(m);
            JOptionPane.showMessageDialog(this, "Datos modificados correctamente.", "Operación exitosa", JOptionPane.INFORMATION_MESSAGE);
            recargarMaquinas();
            
        } catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Campo inválido", JOptionPane.WARNING_MESSAGE); ex.printStackTrace();
        } catch (IllegalStateException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Cambio de estado no realizado", JOptionPane.WARNING_MESSAGE); ex.printStackTrace();
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(),"Error de base de datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
    }//GEN-LAST:event_btnGuardarCambiosActionPerformed

    private void btnComputadoraActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnComputadoraActualizarActionPerformed
        try {
            double nuevaTarifa = Double.parseDouble(txtTarifaComputadoraNueva.getText());
            
            TipoMaquina t = new TipoMaquina();
            t.setId_tipo(tipoComputadora.getId_tipo());
            t.setTarifa_hora(nuevaTarifa);
            
            con.actualizarTarifa(t);
            JOptionPane.showMessageDialog(this, "Se ha actualizado la tarifa correctamente", "Operación exitosa", JOptionPane.INFORMATION_MESSAGE);
            txtTarifaComputadoraNueva.setText("");
            cargarTarifas();
            
        } catch (NumberFormatException ex){
            JOptionPane.showMessageDialog(this, "Ingresa un número, por ejemplo 3.50", "Importe inválido", JOptionPane.WARNING_MESSAGE); ex.printStackTrace();
        } catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(),"Tarifa inválida", JOptionPane.WARNING_MESSAGE); ex.printStackTrace();
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de base de datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
    }//GEN-LAST:event_btnComputadoraActualizarActionPerformed

    private void btnConsolaActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsolaActualizarActionPerformed
        try {
            double nuevaTarifa = Double.parseDouble(txtTarifaConsolaNueva.getText());
            
            TipoMaquina t = new TipoMaquina();
            t.setId_tipo(tipoConsola.getId_tipo());
            t.setTarifa_hora(nuevaTarifa);
            
            con.actualizarTarifa(t);
            JOptionPane.showMessageDialog(this, "Se ha actualizado la tarifa correctamente", "Operación exitosa", JOptionPane.INFORMATION_MESSAGE);
            txtTarifaConsolaNueva.setText("");
            cargarTarifas();
            
        } catch (NumberFormatException ex){
            JOptionPane.showMessageDialog(this, "Ingresa un número, por ejemplo 3.50", "Importe inválido", JOptionPane.WARNING_MESSAGE); ex.printStackTrace();
        } catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(),"Tarfia inválida", JOptionPane.WARNING_MESSAGE); ex.printStackTrace();
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de base de datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }   
    }//GEN-LAST:event_btnConsolaActualizarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnComputadoraActualizar;
    private javax.swing.JButton btnConsolaActualizar;
    private javax.swing.JButton btnGrabar;
    private javax.swing.JButton btnGuardarCambios;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cbxEstadoModificar;
    private javax.swing.JComboBox<String> cbxEstadoNuevo;
    private javax.swing.JFileChooser jFileChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblClienteCod1;
    private javax.swing.JLabel lblClienteCod2;
    private javax.swing.JLabel lblClienteCod4;
    private javax.swing.JLabel lblClienteCod6;
    private javax.swing.JLabel lblComputadoraFoto;
    private javax.swing.JLabel lblConsolaFoto;
    private javax.swing.JLabel lblMaquinaCod;
    private javax.swing.JLabel lblTarifaComputadora;
    private javax.swing.JLabel lblTarifaConsola;
    private javax.swing.JRadioButton rbComputadora;
    private javax.swing.JRadioButton rbConsola;
    private javax.swing.JTabbedPane tabMaquina;
    private javax.swing.JTable tablaMaquinas;
    private javax.swing.JTextField txtNombreModificar;
    private javax.swing.JTextField txtNombreNuevo;
    private javax.swing.JTextField txtTarifaComputadoraNueva;
    private javax.swing.JTextField txtTarifaConsolaNueva;
    // End of variables declaration//GEN-END:variables
}

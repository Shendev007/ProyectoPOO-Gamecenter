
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
        jPanel4 = new javax.swing.JPanel();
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
        jLabel7 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        lblMaquinaCod = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        cbxEstadoModificar = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        btnGuardarCambios = new javax.swing.JButton();
        txtNombreModificar = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        lblClienteCod1 = new javax.swing.JLabel();
        lblComputadoraFoto = new javax.swing.JLabel();
        lblTarifaComputadora = new javax.swing.JLabel();
        lblClienteCod4 = new javax.swing.JLabel();
        txtTarifaComputadoraNueva = new javax.swing.JTextField();
        btnComputadoraActualizar = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        lblClienteCod2 = new javax.swing.JLabel();
        lblConsolaFoto = new javax.swing.JLabel();
        lblTarifaConsola = new javax.swing.JLabel();
        lblClienteCod6 = new javax.swing.JLabel();
        btnConsolaActualizar = new javax.swing.JButton();
        txtTarifaConsolaNueva = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();

        jPanel4.setBackground(new java.awt.Color(70, 105, 140));

        tabMaquina.setBackground(new java.awt.Color(32, 48, 64));
        tabMaquina.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N

        jPanel1.setBackground(new java.awt.Color(70, 105, 140));
        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        jLabel2.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel2.setText("Nombre:");

        txtNombreNuevo.setBackground(new java.awt.Color(32, 48, 64));
        txtNombreNuevo.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        txtNombreNuevo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        jLabel3.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel3.setText("Tipo:");

        buttonGroup1.add(rbComputadora);
        rbComputadora.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        rbComputadora.setText("Computadora");

        buttonGroup1.add(rbConsola);
        rbConsola.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        rbConsola.setText("Consola");

        jLabel4.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel4.setText("Estado:");

        cbxEstadoNuevo.setBackground(new java.awt.Color(32, 48, 64));
        cbxEstadoNuevo.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        cbxEstadoNuevo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Elegir", "Habilitada", "Mantenimiento", "Retirada" }));
        cbxEstadoNuevo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        btnGrabar.setBackground(new java.awt.Color(32, 48, 64));
        btnGrabar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        btnGrabar.setText("Registrar máquina");
        btnGrabar.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        btnGrabar.addActionListener(this::btnGrabarActionPerformed);

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 40)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Registrar máquina");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(148, 148, 148)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 54, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(rbComputadora)
                        .addGap(67, 67, 67)
                        .addComponent(rbConsola))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(cbxEstadoNuevo, javax.swing.GroupLayout.Alignment.LEADING, 0, 410, Short.MAX_VALUE)
                            .addComponent(txtNombreNuevo, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(127, 127, 127))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 386, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnGrabar, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(264, 264, 264))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jLabel1)
                .addGap(41, 41, 41)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNombreNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(rbComputadora)
                    .addComponent(rbConsola))
                .addGap(49, 49, 49)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cbxEstadoNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(48, 48, 48)
                .addComponent(btnGrabar)
                .addContainerGap(48, Short.MAX_VALUE))
        );

        tabMaquina.addTab("Nuevo", jPanel1);

        jPanel2.setBackground(new java.awt.Color(70, 105, 140));
        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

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

        jLabel7.setFont(new java.awt.Font("Dubai", 1, 40)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Modificar máquina");

        jPanel5.setBackground(new java.awt.Color(70, 105, 140));
        jPanel5.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        jPanel5.setEnabled(false);

        lblMaquinaCod.setFont(new java.awt.Font("Dubai", 1, 22)); // NOI18N
        lblMaquinaCod.setText("Máquina: ");

        jLabel10.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel10.setText("Nombre:");

        cbxEstadoModificar.setBackground(new java.awt.Color(32, 48, 64));
        cbxEstadoModificar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        cbxEstadoModificar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Elegir", "Habilitada", "Mantenimiento", "Retirada" }));
        cbxEstadoModificar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        jLabel11.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel11.setText("Estado:");

        btnGuardarCambios.setBackground(new java.awt.Color(32, 48, 64));
        btnGuardarCambios.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        btnGuardarCambios.setText("GUARDAR CAMBIOS");
        btnGuardarCambios.addActionListener(this::btnGuardarCambiosActionPerformed);

        txtNombreModificar.setBackground(new java.awt.Color(32, 48, 64));
        txtNombreModificar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        txtNombreModificar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMaquinaCod, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnGuardarCambios, javax.swing.GroupLayout.PREFERRED_SIZE, 282, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel11))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(cbxEstadoModificar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNombreModificar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 10, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblMaquinaCod)
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtNombreModificar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(cbxEstadoModificar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnGuardarCambios, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        tabMaquina.addTab("Modificar", jPanel2);

        jPanel3.setBackground(new java.awt.Color(70, 105, 140));
        jPanel3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        jLabel8.setFont(new java.awt.Font("Dubai", 1, 40)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Tarifas por hora");

        jPanel6.setBackground(new java.awt.Color(70, 105, 140));
        jPanel6.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        jPanel6.setEnabled(false);

        lblClienteCod1.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        lblClienteCod1.setText("Computadora");

        lblComputadoraFoto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/computadora.png"))); // NOI18N
        lblComputadoraFoto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        lblTarifaComputadora.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblTarifaComputadora.setText("Tarifa actual: ");

        lblClienteCod4.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblClienteCod4.setText("Tarifa nueva (S/):");

        txtTarifaComputadoraNueva.setBackground(new java.awt.Color(32, 48, 64));
        txtTarifaComputadoraNueva.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        txtTarifaComputadoraNueva.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        btnComputadoraActualizar.setBackground(new java.awt.Color(32, 48, 64));
        btnComputadoraActualizar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        btnComputadoraActualizar.setText("Actualizar");
        btnComputadoraActualizar.addActionListener(this::btnComputadoraActualizarActionPerformed);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(lblClienteCod1))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(88, 88, 88)
                        .addComponent(lblComputadoraFoto))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblClienteCod4, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTarifaComputadoraNueva)
                            .addComponent(btnComputadoraActualizar, javax.swing.GroupLayout.DEFAULT_SIZE, 296, Short.MAX_VALUE)
                            .addComponent(lblTarifaComputadora, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(37, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblClienteCod1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblComputadoraFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTarifaComputadora, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(lblClienteCod4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTarifaComputadoraNueva, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnComputadoraActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(70, 105, 140));
        jPanel7.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        jPanel7.setEnabled(false);

        lblClienteCod2.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        lblClienteCod2.setText("Consola");

        lblConsolaFoto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/consola.png"))); // NOI18N
        lblConsolaFoto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        lblTarifaConsola.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblTarifaConsola.setText("Tarifa actual:");

        lblClienteCod6.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblClienteCod6.setText("Tarifa nueva (S/):");

        btnConsolaActualizar.setBackground(new java.awt.Color(32, 48, 64));
        btnConsolaActualizar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        btnConsolaActualizar.setText("Actualizar");
        btnConsolaActualizar.addActionListener(this::btnConsolaActualizarActionPerformed);

        txtTarifaConsolaNueva.setBackground(new java.awt.Color(32, 48, 64));
        txtTarifaConsolaNueva.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        txtTarifaConsolaNueva.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(88, 88, 88)
                .addComponent(lblConsolaFoto)
                .addContainerGap(96, Short.MAX_VALUE))
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(lblClienteCod2, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtTarifaConsolaNueva)
                    .addComponent(btnConsolaActualizar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblTarifaConsola, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblClienteCod6, javax.swing.GroupLayout.DEFAULT_SIZE, 302, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblClienteCod2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblConsolaFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTarifaConsola)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblClienteCod6, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTarifaConsolaNueva, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnConsolaActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 45, Short.MAX_VALUE)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(jLabel8))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(94, 94, 94)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        tabMaquina.addTab("Tarifa", jPanel3);

        jLabel6.setFont(new java.awt.Font("Dubai", 1, 48)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("GameCenter");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addComponent(tabMaquina, javax.swing.GroupLayout.PREFERRED_SIZE, 829, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap(37, Short.MAX_VALUE)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(tabMaquina, javax.swing.GroupLayout.PREFERRED_SIZE, 538, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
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

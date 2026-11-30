
package vista.panels;

import controlador.ControladorCliente;
import controlador.ControladorMembresia;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import modelo.Cliente;
import utilitario.ErrorBaseDatosException;
import javax.swing.JOptionPane;
import java.util.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.DateFormatter;
import modelo.ClienteRegular;
import modelo.Membresia;

public class PnlCliente extends javax.swing.JPanel {
    
    ControladorCliente con = new ControladorCliente();
    ControladorMembresia conMembresia = new ControladorMembresia();
    String idClienteSeleccionado;
    Cliente clienteMembresia;
    DateTimeFormatter formatoMembresia = DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);

    public PnlCliente() {
        initComponents();
        recargarClientes();
        lblClienteMembresia.setText("Cliente pendiente de búsqueda");
        btnGuardarMembresia.setEnabled(false);
        
        //USA EN LOS ENCABEZADOS DE LA TABLA LA FUENTE QUE SE ELIGIÓ.
        tablaClientes.getTableHeader().setFont(tablaClientes.getFont().deriveFont(java.awt.Font.BOLD));
    }
    
    public void recargarClientes(){
        try {
            List<Cliente> lista = con.listarClientes();
            idClienteSeleccionado=null;
            DefaultTableModel dt = (DefaultTableModel) tablaClientes.getModel();
            dt.setRowCount(0);
            
            for(Cliente c:lista){
                Object[] o = {
                    c.getId_cliente(), c.getDni(), c.getNombre(), c.getTelefono(), c.getNametag()
                };
                dt.addRow(o);
            }
            
            txtBuscarDni.setText("");
            lblClienteCod.setText("Cliente: ");
            txtNombreModificar.setText("");
            txtDniModificar.setText("");
            txtTelefonoModificar.setText("");
            txtNametagModificar.setText("");
            
        } catch (ErrorBaseDatosException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de base de datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        tabCliente = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtDniNuevo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNombreNuevo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtTelefonoNuevo = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtNametagNuevo = new javax.swing.JTextField();
        btnGrabar = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        txtBuscarDni = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaClientes = new javax.swing.JTable();
        lblClienteCod = new javax.swing.JLabel();
        txtDniModificar = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtNombreModificar = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtTelefonoModificar = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txtNametagModificar = new javax.swing.JTextField();
        btnGuardarCambios = new javax.swing.JButton();
        jLabel14 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        btnConsultar = new javax.swing.JButton();
        btnRecargar = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        lblClienteMembresia = new javax.swing.JLabel();
        txtDescuentoMembresia = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        txtDniMembresia = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        txtFinMembresia = new javax.swing.JTextField();
        btnBuscarClienteMembresia = new javax.swing.JButton();
        jLabel18 = new javax.swing.JLabel();
        txtInicioMembresia = new javax.swing.JTextField();
        btnGuardarMembresia = new javax.swing.JButton();
        lblFotoVIP = new javax.swing.JLabel();

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        jPanel1.setBackground(new java.awt.Color(70, 105, 140));

        jLabel2.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel2.setText("DNI:");

        txtDniNuevo.setBackground(new java.awt.Color(32, 48, 64));
        txtDniNuevo.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel3.setText("Nombre:");

        txtNombreNuevo.setBackground(new java.awt.Color(32, 48, 64));
        txtNombreNuevo.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel4.setText("Teléfono");

        txtTelefonoNuevo.setBackground(new java.awt.Color(32, 48, 64));
        txtTelefonoNuevo.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel5.setText("Nametag:");

        txtNametagNuevo.setBackground(new java.awt.Color(32, 48, 64));
        txtNametagNuevo.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        btnGrabar.setBackground(new java.awt.Color(32, 48, 64));
        btnGrabar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        btnGrabar.setText("GRABAR");
        btnGrabar.addActionListener(this::btnGrabarActionPerformed);

        jLabel9.setFont(new java.awt.Font("Dubai", 1, 36)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("REGISTRAR NUEVO CLIENTE");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(296, 296, 296)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtTelefonoNuevo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNametagNuevo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(30, 30, 30))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3))
                                .addGap(82, 82, 82)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtNombreNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtDniNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 18, Short.MAX_VALUE)))
                        .addGap(224, 224, 224)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnGrabar)
                .addGap(342, 342, 342))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel9)
                .addGap(53, 53, 53)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtDniNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtNombreNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTelefonoNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtNametagNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(91, 91, 91)
                .addComponent(btnGrabar)
                .addContainerGap(128, Short.MAX_VALUE))
        );

        tabCliente.addTab("Nuevo", jPanel1);

        jPanel2.setBackground(new java.awt.Color(70, 105, 140));

        jLabel7.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel7.setText("BUSCAR DNI:");

        txtBuscarDni.setBackground(new java.awt.Color(32, 48, 64));
        txtBuscarDni.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        tablaClientes.setBackground(new java.awt.Color(32, 48, 64));
        tablaClientes.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        tablaClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "DNI", "Nombre", "Telefono", "Nametag"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaClientes.setShowHorizontalLines(true);
        tablaClientes.setShowVerticalLines(true);
        tablaClientes.getTableHeader().setReorderingAllowed(false);
        tablaClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaClientesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablaClientes);

        lblClienteCod.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblClienteCod.setText("Cliente: ");

        txtDniModificar.setBackground(new java.awt.Color(32, 48, 64));
        txtDniModificar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel10.setText("DNI:");

        jLabel11.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel11.setText("Nombre:");

        txtNombreModificar.setBackground(new java.awt.Color(32, 48, 64));
        txtNombreModificar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        jLabel12.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel12.setText("Teléfono:");

        txtTelefonoModificar.setBackground(new java.awt.Color(32, 48, 64));
        txtTelefonoModificar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        jLabel13.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel13.setText("Nametag:");

        txtNametagModificar.setBackground(new java.awt.Color(32, 48, 64));
        txtNametagModificar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        btnGuardarCambios.setBackground(new java.awt.Color(32, 48, 64));
        btnGuardarCambios.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        btnGuardarCambios.setText("GUARDAR CAMBIOS");
        btnGuardarCambios.addActionListener(this::btnGuardarCambiosActionPerformed);

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("MODIFICAR");

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 36)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("LISTA DE CLIENTES");

        btnConsultar.setBackground(new java.awt.Color(32, 48, 64));
        btnConsultar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        btnConsultar.setText("Consultar");
        btnConsultar.addActionListener(this::btnConsultarActionPerformed);

        btnRecargar.setBackground(new java.awt.Color(32, 48, 64));
        btnRecargar.setText("↻");
        btnRecargar.addActionListener(this::btnRecargarActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel14, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addGap(168, 168, 168)
                                            .addComponent(jLabel10))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                            .addGap(126, 126, 126)
                                            .addComponent(jLabel11)))
                                    .addGap(18, 18, 18)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtDniModificar)
                                        .addComponent(txtNombreModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(109, 109, 109)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel12)
                                        .addComponent(jLabel13))
                                    .addGap(18, 18, 18))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                    .addGap(333, 333, 333)
                                    .addComponent(btnGuardarCambios)
                                    .addGap(35, 35, 35)))
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtNametagModificar)
                                .addComponent(txtTelefonoModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(lblClienteCod, javax.swing.GroupLayout.PREFERRED_SIZE, 442, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(368, 368, 368))))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addGap(18, 18, 18)
                        .addComponent(txtBuscarDni, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(183, 183, 183)
                        .addComponent(btnRecargar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 782, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 42, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtBuscarDni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel7)
                        .addComponent(btnRecargar, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblClienteCod)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtDniModificar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12)
                    .addComponent(txtTelefonoModificar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtNombreModificar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13)
                    .addComponent(txtNametagModificar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnGuardarCambios)
                .addGap(54, 54, 54))
        );

        tabCliente.addTab("Lista y Modificar", jPanel2);

        jPanel3.setBackground(new java.awt.Color(70, 105, 140));

        jLabel6.setFont(new java.awt.Font("Dubai", 1, 48)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Membresía VIP");

        lblClienteMembresia.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        lblClienteMembresia.setText("Cliente: ");

        txtDescuentoMembresia.setBackground(new java.awt.Color(32, 48, 64));
        txtDescuentoMembresia.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        txtDescuentoMembresia.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtDescuentoMembresia.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        jLabel15.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel15.setText("DNI del cliente");

        jLabel16.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel16.setText("Fecha de vencimiento");

        txtDniMembresia.setBackground(new java.awt.Color(32, 48, 64));
        txtDniMembresia.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        txtDniMembresia.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        jLabel17.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel17.setText("Fecha de inicio");

        txtFinMembresia.setBackground(new java.awt.Color(32, 48, 64));
        txtFinMembresia.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        txtFinMembresia.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtFinMembresia.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        btnBuscarClienteMembresia.setBackground(new java.awt.Color(32, 48, 64));
        btnBuscarClienteMembresia.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnBuscarClienteMembresia.setText("Buscar");
        btnBuscarClienteMembresia.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        btnBuscarClienteMembresia.addActionListener(this::btnBuscarClienteMembresiaActionPerformed);

        jLabel18.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel18.setText("Descuento (%)");

        txtInicioMembresia.setBackground(new java.awt.Color(32, 48, 64));
        txtInicioMembresia.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        txtInicioMembresia.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtInicioMembresia.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        btnGuardarMembresia.setBackground(new java.awt.Color(32, 48, 64));
        btnGuardarMembresia.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnGuardarMembresia.setText("Guardar membresía");
        btnGuardarMembresia.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        btnGuardarMembresia.addActionListener(this::btnGuardarMembresiaActionPerformed);

        lblFotoVIP.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 378, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnBuscarClienteMembresia, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(112, 112, 112))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(lblFotoVIP, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(btnGuardarMembresia, javax.swing.GroupLayout.PREFERRED_SIZE, 301, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addComponent(jLabel18)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(txtDescuentoMembresia, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(lblClienteMembresia)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addComponent(jLabel17)
                            .addGap(18, 18, 18)
                            .addComponent(txtInicioMembresia, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jLabel16)
                            .addGap(12, 12, 12)
                            .addComponent(txtFinMembresia, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(41, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addGap(45, 45, 45)
                    .addComponent(jLabel15)
                    .addContainerGap(665, Short.MAX_VALUE)))
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addGap(210, 210, 210)
                    .addComponent(txtDniMembresia, javax.swing.GroupLayout.PREFERRED_SIZE, 363, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(287, Short.MAX_VALUE)))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel6)
                .addGap(28, 28, 28)
                .addComponent(btnBuscarClienteMembresia)
                .addGap(8, 8, 8)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(lblClienteMembresia)
                        .addGap(60, 60, 60))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel16)
                        .addComponent(jLabel17)
                        .addComponent(txtFinMembresia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtInicioMembresia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel18)
                    .addComponent(txtDescuentoMembresia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnGuardarMembresia, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblFotoVIP, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26))
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addGap(132, 132, 132)
                    .addComponent(jLabel15)
                    .addContainerGap(441, Short.MAX_VALUE)))
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addGap(131, 131, 131)
                    .addComponent(txtDniMembresia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(440, Short.MAX_VALUE)))
        );

        tabCliente.addTab("Membresía", jPanel3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabCliente)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tablaClientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaClientesMouseClicked
        int fila = tablaClientes.getSelectedRow();
        if(fila<0){
            return;
        }
        
        idClienteSeleccionado = (String)tablaClientes.getValueAt(fila, 0);
        
        lblClienteCod.setText("Cliente: "+idClienteSeleccionado);
        txtDniModificar.setText((String)tablaClientes.getValueAt(fila, 1));
        txtNombreModificar.setText((String)tablaClientes.getValueAt(fila, 2));
        txtTelefonoModificar.setText((String)tablaClientes.getValueAt(fila, 3));
        txtNametagModificar.setText((String)tablaClientes.getValueAt(fila, 4));
    }//GEN-LAST:event_tablaClientesMouseClicked

    private void btnGuardarCambiosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarCambiosActionPerformed
        if(idClienteSeleccionado == null){
            JOptionPane.showMessageDialog(this, "Selecciona un cliente de la tabla", "Error al modificar", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            Cliente c = new ClienteRegular();
            c.setId_cliente(idClienteSeleccionado);
            c.setNombre(txtNombreModificar.getText());
            c.setDni(txtDniModificar.getText());
            c.setTelefono(txtTelefonoModificar.getText());
            c.setNametag(txtNametagModificar.getText());
            con.modificarCliente(c);
            
            JOptionPane.showMessageDialog(this, "Cliente modificado correctamente", "Cambio completo", JOptionPane.INFORMATION_MESSAGE);
            tablaClientes.clearSelection();
            recargarClientes();
            
        } catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Campo inválido", JOptionPane.WARNING_MESSAGE); ex.printStackTrace();
        } catch (IllegalStateException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(),"Cambios no guardados", JOptionPane.WARNING_MESSAGE); ex.printStackTrace();
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(),"Error de base de datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
        
    }//GEN-LAST:event_btnGuardarCambiosActionPerformed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        String dni = txtBuscarDni.getText();
        if(!dni.matches("[0-9]{8}") || dni.isBlank()){
            JOptionPane.showMessageDialog(this, "Ingresa un DNI de 8 dígitos", "Error de ingreso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            Cliente c = con.buscarPorDni(dni);
            if(c==null){
                JOptionPane.showMessageDialog(this, "Cliente no encontrado", "Error de ingreso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            DefaultTableModel dt = (DefaultTableModel) tablaClientes.getModel();
            dt.setRowCount(0);
            Object o[] ={c.getId_cliente(), c.getDni(), c.getNombre(),
                    c.getTelefono(), c.getNametag()
            };
            dt.addRow(o);
            
            txtBuscarDni.setText("");
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(),"Error de base de datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void btnRecargarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRecargarActionPerformed
        recargarClientes();
    }//GEN-LAST:event_btnRecargarActionPerformed

    private void btnGrabarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGrabarActionPerformed
        try {
            Cliente c = new ClienteRegular();
            c.setDni(txtDniNuevo.getText());
            c.setNombre(txtNombreNuevo.getText());
            c.setTelefono(txtTelefonoNuevo.getText());
            c.setNametag(txtNametagNuevo.getText());
            con.registrarCliente(c);

            JOptionPane.showMessageDialog(this, "Cliente registrado correctamente", "Operación exitosa", JOptionPane.INFORMATION_MESSAGE);
            recargarClientes();
            txtDniNuevo.setText("");
            txtNombreNuevo.setText("");
            txtTelefonoNuevo.setText("");
            txtNametagNuevo.setText("");

        } catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Campo inválido", JOptionPane.WARNING_MESSAGE); ex.printStackTrace();
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de base de datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
    }//GEN-LAST:event_btnGrabarActionPerformed

    private void btnGuardarMembresiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarMembresiaActionPerformed
        
        String dniActual = txtDniMembresia.getText();
        if(clienteMembresia == null || !dniActual.equals(clienteMembresia.getDni())) {
            clienteMembresia = null;
            btnGuardarMembresia.setEnabled(false);
            lblClienteMembresia.setText("Cliente pendiente de búsqueda");
            JOptionPane.showMessageDialog(this, "Busca al cliente antes de guardar.");
            return;
        }
        
        try {
            LocalDate inicio = LocalDate.parse(txtInicioMembresia.getText().trim(), formatoMembresia);
            
            LocalDate fin = LocalDate.parse(txtFinMembresia.getText().trim(), formatoMembresia);
            
            String textoDescuento = txtDescuentoMembresia.getText().trim();
            
            if (!textoDescuento.matches("[0-9]{1,2}([.,][0-9]{1,2})?")) {
                JOptionPane.showMessageDialog(this,"Ingresa un descuento como 10 o 12,50.");
                return;
            }
            
            double descuento = Double.parseDouble(textoDescuento.replace(',', '.'));
            
            Membresia membresia = new Membresia(clienteMembresia, inicio, fin, descuento);
            conMembresia.registrarMembresia(membresia);
            
            JOptionPane.showMessageDialog(this,"Membresía registrada para " + clienteMembresia.getNombre() + ".");
            
            clienteMembresia = null;
            txtDniMembresia.setText("");
            txtInicioMembresia.setText("");
            txtFinMembresia.setText("");
            txtDescuentoMembresia.setText("");
            lblClienteMembresia.setText("Cliente pendiente de búsqueda");
            btnGuardarMembresia.setEnabled(false);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Ingresa fechas válidas con el formato DD-MM-YYYY.");
        } catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage());
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de la base de datos", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnGuardarMembresiaActionPerformed

    private void btnBuscarClienteMembresiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarClienteMembresiaActionPerformed
        String dni = txtDniMembresia.getText();
        
        clienteMembresia = null;
        btnGuardarMembresia.setEnabled(false);
        lblClienteMembresia.setText("Cliente pendiente de búsqueda");
        
        if(!dni.matches("[0-9]{8}")) {
            JOptionPane.showMessageDialog(this, "El DNI debe tener 8 dígitos.");
            return;
        }
        
        try {
            clienteMembresia = con.buscarPorDni(dni);
            
            if(clienteMembresia == null){
                lblClienteMembresia.setText("Cliente no encontrado");
                return;
            }
            
            lblClienteMembresia.setText("Cliente: "+ clienteMembresia.getNombre());
            btnGuardarMembresia.setEnabled(true);
            
        } catch (ErrorBaseDatosException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de base de datos", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnBuscarClienteMembresiaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscarClienteMembresia;
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnGrabar;
    private javax.swing.JButton btnGuardarCambios;
    private javax.swing.JButton btnGuardarMembresia;
    private javax.swing.JButton btnRecargar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel lblClienteCod;
    private javax.swing.JLabel lblClienteMembresia;
    private javax.swing.JLabel lblFotoVIP;
    private javax.swing.JTabbedPane tabCliente;
    private javax.swing.JTable tablaClientes;
    private javax.swing.JTextField txtBuscarDni;
    private javax.swing.JTextField txtDescuentoMembresia;
    private javax.swing.JTextField txtDniMembresia;
    private javax.swing.JTextField txtDniModificar;
    private javax.swing.JTextField txtDniNuevo;
    private javax.swing.JTextField txtFinMembresia;
    private javax.swing.JTextField txtInicioMembresia;
    private javax.swing.JTextField txtNametagModificar;
    private javax.swing.JTextField txtNametagNuevo;
    private javax.swing.JTextField txtNombreModificar;
    private javax.swing.JTextField txtNombreNuevo;
    private javax.swing.JTextField txtTelefonoModificar;
    private javax.swing.JTextField txtTelefonoNuevo;
    // End of variables declaration//GEN-END:variables
}

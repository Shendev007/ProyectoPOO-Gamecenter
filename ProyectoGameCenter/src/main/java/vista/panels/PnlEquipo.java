
package vista.panels;

import controlador.ControladorEquipo;
import java.util.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Cliente;
import modelo.Equipo;
import utilitario.ErrorBaseDatosException;
import vista.dialogs.DlgSeleccionarClienteEmergente;
import vista.dialogs.DlgVerEquipos;

public class PnlEquipo extends javax.swing.JPanel {

    controlador.ControladorEquipo con = new ControladorEquipo();
    List<Cliente> integrantes = new ArrayList<>();
    
    public PnlEquipo() {
        initComponents();
        
        //USA EN LOS ENCABEZADOS DE LA TABLA LA FUENTE QUE SE ELIGIÓ.
        tablaIntegrantes.getTableHeader().setFont(tablaIntegrantes.getFont().deriveFont(java.awt.Font.BOLD));
    }

    public void limpiarFormulario(){
        txtNombreEquipo.setText("");
        integrantes.clear();
        
        DefaultTableModel dt = (DefaultTableModel) tablaIntegrantes.getModel();
        dt.setRowCount(0);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNombreEquipo = new javax.swing.JTextField();
        btnQuitar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaIntegrantes = new javax.swing.JTable();
        btnRegistrar = new javax.swing.JButton();
        btnBorrar = new javax.swing.JButton();
        btnVerEquipos = new javax.swing.JButton();

        setBackground(new java.awt.Color(70, 105, 140));

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 48)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("REGISTRAR NUEVO");

        jLabel2.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel2.setText("Nombre del equipo:");

        txtNombreEquipo.setBackground(new java.awt.Color(32, 48, 64));
        txtNombreEquipo.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        txtNombreEquipo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        btnQuitar.setBackground(new java.awt.Color(32, 48, 64));
        btnQuitar.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnQuitar.setText("Quitar seleccionado");
        btnQuitar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        btnQuitar.addActionListener(this::btnQuitarActionPerformed);

        btnAgregar.setBackground(new java.awt.Color(32, 48, 64));
        btnAgregar.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnAgregar.setText("Agregar integrante");
        btnAgregar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);

        tablaIntegrantes.setBackground(new java.awt.Color(32, 48, 64));
        tablaIntegrantes.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        tablaIntegrantes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "DNI", "Nombre"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaIntegrantes.setShowHorizontalLines(true);
        tablaIntegrantes.setShowVerticalLines(true);
        tablaIntegrantes.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tablaIntegrantes);

        btnRegistrar.setBackground(new java.awt.Color(32, 48, 64));
        btnRegistrar.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnRegistrar.setText("Registrar equipo");
        btnRegistrar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);

        btnBorrar.setBackground(new java.awt.Color(32, 48, 64));
        btnBorrar.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnBorrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/basura.png"))); // NOI18N
        btnBorrar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        btnBorrar.addActionListener(this::btnBorrarActionPerformed);

        btnVerEquipos.setBackground(new java.awt.Color(32, 48, 64));
        btnVerEquipos.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnVerEquipos.setText("Ver equipos");
        btnVerEquipos.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        btnVerEquipos.addActionListener(this::btnVerEquiposActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 860, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(291, 291, 291))
            .addGroup(layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(btnBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnVerEquipos, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(39, 39, 39)
                        .addComponent(txtNombreEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 554, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(44, 44, 44)
                    .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(566, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNombreEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addComponent(btnQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnVerEquipos, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(32, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(203, 203, 203)
                    .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(407, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnQuitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarActionPerformed
        int fila = tablaIntegrantes.getSelectedRow();

        if(fila<0){
            JOptionPane.showMessageDialog(this, "Selecciona al integrante que deseas quitar.", "Error de selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        integrantes.remove(fila);

        DefaultTableModel dt = (DefaultTableModel) tablaIntegrantes.getModel();
        dt.removeRow(fila);
    }//GEN-LAST:event_btnQuitarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        if(integrantes.size()>= 5){
            JOptionPane.showMessageDialog(this, "El equipo ya tiene 5 integrantes.", "Lista de jugadores completa", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        //SE LLAMA AL JDIALOG "DlgSeleccionarClienteEmergente"
        java.awt.Frame ventana = JOptionPane.getFrameForComponent(this);
        DlgSeleccionarClienteEmergente dialog = new DlgSeleccionarClienteEmergente(ventana,true);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        Cliente elegido = dialog.getClienteSeleccionado();

        if(elegido == null){
            return;
        }

        for (Cliente c: integrantes){
            if(c.getId_cliente().equals(elegido.getId_cliente())){
                JOptionPane.showMessageDialog(this, "Este cliente ya está en el equipo.", "Error de selección", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        integrantes.add(elegido);
        DefaultTableModel dt = (DefaultTableModel) tablaIntegrantes.getModel();
        Object [] o = {
            elegido.getDni(), elegido.getNombre()
        };
        dt.addRow(o);
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        try {
            Equipo e = new Equipo();
            e.setNombre_equipo(txtNombreEquipo.getText());
            e.setIntegrantes(integrantes);
            con.registrarEquipo(e);

            JOptionPane.showMessageDialog(this,"Equipo registrado correctamente. Código: "+ e.getId_equipo(), "Proceso existoso", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();

        } catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Revisa los datos del equipo", JOptionPane.WARNING_MESSAGE); ex.printStackTrace();
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error en la base de datos", JOptionPane.ERROR_MESSAGE); ex.printStackTrace();
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBorrarActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_btnBorrarActionPerformed

    private void btnVerEquiposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerEquiposActionPerformed
        try {
            List<Equipo> lista = con.listarEquipos();
            
            if(lista.isEmpty()){
                JOptionPane.showMessageDialog(this, "Todavía no hay equipos registrados.");
                return;
            }
            
            //SE LLAMA AL JDIALOG "DlgVerEquipos"
            java.awt.Frame ventana = JOptionPane.getFrameForComponent(this);
            DlgVerEquipos dialog = new DlgVerEquipos(ventana, true); 
            dialog.cargarEquipos(lista);
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);
            
        } catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Revisa los datos del equipo", JOptionPane.WARNING_MESSAGE);
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Revisa los datos del equipo", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnVerEquiposActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnBorrar;
    private javax.swing.JButton btnQuitar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnVerEquipos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaIntegrantes;
    private javax.swing.JTextField txtNombreEquipo;
    // End of variables declaration//GEN-END:variables
}


package vista.forms;

import java.awt.CardLayout;
import vista.panels.PnlAlquiler;
import vista.panels.PnlCliente;
import vista.panels.PnlEquipo;
import vista.panels.PnlMaquina;
import vista.panels.PnlReportesAlquiler;

public class FrmPrincipal extends javax.swing.JFrame {
    
    public FrmPrincipal() {
        initComponents();
        pnlContenido.add(new PnlAlquiler(), "alquiler");
        pnlContenido.add(new PnlCliente(), "clientes");
        pnlContenido.add(new PnlMaquina(), "maquinas");
        pnlContenido.add(new PnlReportesAlquiler(), "reportes");
        pnlContenido.add(new PnlEquipo(), "equipos");
        
        //AJUSTA EL TAMAÑO DE LOS COMPONENTES AL PREFERIDO.
        pack();
        setLocationRelativeTo(null);
        tbtnAlquiler.doClick();
    }
    //MUESTRA LOS PANELES DE LA DERECHA CON CardLayout.
    public void mostrarPanel(String nombre){
        CardLayout layout = (CardLayout) pnlContenido.getLayout();
        layout.show(pnlContenido, nombre);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btngMenu = new javax.swing.ButtonGroup();
        pnlMenu = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        tbtnAlquiler = new javax.swing.JToggleButton();
        tbtnTorneos = new javax.swing.JToggleButton();
        tbtnEquipos = new javax.swing.JToggleButton();
        tbtnMaquinas = new javax.swing.JToggleButton();
        tbtnClientes = new javax.swing.JToggleButton();
        tbtnReportes = new javax.swing.JToggleButton();
        pnlContenido = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        pnlMenu.setBackground(new java.awt.Color(32, 48, 64));
        pnlMenu.setPreferredSize(new java.awt.Dimension(190, 650));

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/logo.png"))); // NOI18N

        tbtnAlquiler.setBackground(new java.awt.Color(32, 45, 56));
        btngMenu.add(tbtnAlquiler);
        tbtnAlquiler.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        tbtnAlquiler.setText("ALQUILER");
        tbtnAlquiler.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 2, true));
        tbtnAlquiler.addActionListener(this::tbtnAlquilerActionPerformed);

        tbtnTorneos.setBackground(new java.awt.Color(32, 45, 56));
        btngMenu.add(tbtnTorneos);
        tbtnTorneos.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        tbtnTorneos.setText("TORNEOS");
        tbtnTorneos.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 2, true));

        tbtnEquipos.setBackground(new java.awt.Color(32, 45, 56));
        btngMenu.add(tbtnEquipos);
        tbtnEquipos.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        tbtnEquipos.setText("EQUIPOS");
        tbtnEquipos.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 2, true));
        tbtnEquipos.addActionListener(this::tbtnEquiposActionPerformed);

        tbtnMaquinas.setBackground(new java.awt.Color(32, 45, 56));
        btngMenu.add(tbtnMaquinas);
        tbtnMaquinas.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        tbtnMaquinas.setText("MÁQUINAS");
        tbtnMaquinas.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 2, true));
        tbtnMaquinas.addActionListener(this::tbtnMaquinasActionPerformed);

        tbtnClientes.setBackground(new java.awt.Color(32, 45, 56));
        btngMenu.add(tbtnClientes);
        tbtnClientes.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        tbtnClientes.setText("CLIENTES");
        tbtnClientes.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 2, true));
        tbtnClientes.addActionListener(this::tbtnClientesActionPerformed);

        tbtnReportes.setBackground(new java.awt.Color(32, 45, 56));
        btngMenu.add(tbtnReportes);
        tbtnReportes.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        tbtnReportes.setText("REPORTES");
        tbtnReportes.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 2, true));
        tbtnReportes.addActionListener(this::tbtnReportesActionPerformed);

        javax.swing.GroupLayout pnlMenuLayout = new javax.swing.GroupLayout(pnlMenu);
        pnlMenu.setLayout(pnlMenuLayout);
        pnlMenuLayout.setHorizontalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblLogo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tbtnAlquiler, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(tbtnTorneos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(tbtnEquipos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(tbtnMaquinas, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(tbtnClientes, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(tbtnReportes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlMenuLayout.setVerticalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addComponent(lblLogo)
                .addGap(26, 26, 26)
                .addComponent(tbtnAlquiler, javax.swing.GroupLayout.DEFAULT_SIZE, 60, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(tbtnClientes, javax.swing.GroupLayout.DEFAULT_SIZE, 60, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(tbtnMaquinas, javax.swing.GroupLayout.DEFAULT_SIZE, 60, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(tbtnEquipos, javax.swing.GroupLayout.DEFAULT_SIZE, 60, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(tbtnTorneos, javax.swing.GroupLayout.DEFAULT_SIZE, 60, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(tbtnReportes, javax.swing.GroupLayout.DEFAULT_SIZE, 60, Short.MAX_VALUE)
                .addGap(24, 24, 24))
        );

        getContentPane().add(pnlMenu, java.awt.BorderLayout.LINE_START);

        pnlContenido.setPreferredSize(new java.awt.Dimension(860, 650));
        pnlContenido.setLayout(new java.awt.CardLayout());
        getContentPane().add(pnlContenido, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tbtnAlquilerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tbtnAlquilerActionPerformed
        mostrarPanel("alquiler");
    }//GEN-LAST:event_tbtnAlquilerActionPerformed

    private void tbtnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tbtnClientesActionPerformed
        mostrarPanel("clientes");
    }//GEN-LAST:event_tbtnClientesActionPerformed

    private void tbtnMaquinasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tbtnMaquinasActionPerformed
        mostrarPanel("maquinas");
    }//GEN-LAST:event_tbtnMaquinasActionPerformed

    private void tbtnReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tbtnReportesActionPerformed
        mostrarPanel("reportes");
    }//GEN-LAST:event_tbtnReportesActionPerformed

    private void tbtnEquiposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tbtnEquiposActionPerformed
        mostrarPanel("equipos");
    }//GEN-LAST:event_tbtnEquiposActionPerformed

    public static void main(String args[]) {
        /* Create and display the form */
        com.formdev.flatlaf.FlatDarkLaf.setup();
        
        java.awt.EventQueue.invokeLater(() -> {
            new FrmPrincipal().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup btngMenu;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JPanel pnlContenido;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JToggleButton tbtnAlquiler;
    private javax.swing.JToggleButton tbtnClientes;
    private javax.swing.JToggleButton tbtnEquipos;
    private javax.swing.JToggleButton tbtnMaquinas;
    private javax.swing.JToggleButton tbtnReportes;
    private javax.swing.JToggleButton tbtnTorneos;
    // End of variables declaration//GEN-END:variables
}

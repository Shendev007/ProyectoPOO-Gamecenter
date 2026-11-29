
package vista.panels;

import controlador.ControladorReporte;
import java.math.BigDecimal;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.dto.IngresoDiarioDTO;
import utilitario.*;

public class PnlReportesAlquiler extends javax.swing.JPanel {

    ControladorReporte con = new ControladorReporte();
    
    public PnlReportesAlquiler() {
        initComponents();
        String hoy = LocalDate.now().toString();
        txtDesde.setText(hoy);
        txtHasta.setText(hoy);
        
        //USA EN LOS ENCABEZADOS DE LA TABLA LA FUENTE QUE SE ELIGIÓ.
        tablaIngresos.getTableHeader().setFont(tablaIngresos.getFont().deriveFont(java.awt.Font.BOLD));
    }
    
    public String formatearTiempo(int minutos){
        return (minutos/60) + " h " + (minutos % 60) + " min";
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtDesde = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtHasta = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaIngresos = new javax.swing.JTable();
        btnConsultar = new javax.swing.JButton();
        lblTotalAlquileres = new javax.swing.JLabel();
        lblTiempoTotal = new javax.swing.JLabel();
        lblIngresoTotal = new javax.swing.JLabel();

        setBackground(new java.awt.Color(70, 105, 140));

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 36)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("INGRESOS DIARIOS POR ALQUILERES");

        jLabel7.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel7.setText("Desde:");

        txtDesde.setBackground(new java.awt.Color(32, 48, 64));
        txtDesde.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        jLabel8.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        jLabel8.setText("Hasta:");

        txtHasta.setBackground(new java.awt.Color(32, 48, 64));
        txtHasta.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N

        tablaIngresos.setBackground(new java.awt.Color(32, 48, 64));
        tablaIngresos.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        tablaIngresos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Fecha", "Alquileres", "Tiempo contratado", "Ingreso (S/)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaIngresos.setShowHorizontalLines(true);
        tablaIngresos.setShowVerticalLines(true);
        tablaIngresos.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tablaIngresos);

        btnConsultar.setBackground(new java.awt.Color(32, 48, 64));
        btnConsultar.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        btnConsultar.setText("Consultar");
        btnConsultar.addActionListener(this::btnConsultarActionPerformed);

        lblTotalAlquileres.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblTotalAlquileres.setText("Alquileres:");

        lblTiempoTotal.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblTiempoTotal.setText("Tiempo contratado:");

        lblIngresoTotal.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblIngresoTotal.setText("Ingreso total:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(79, 79, 79)
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtDesde, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtHasta, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(40, 40, 40)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addComponent(lblTotalAlquileres, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(39, 39, 39)
                                        .addComponent(lblTiempoTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(lblIngresoTotal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 780, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 34, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtDesde, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(txtHasta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnConsultar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 381, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTotalAlquileres)
                    .addComponent(lblTiempoTotal)
                    .addComponent(lblIngresoTotal))
                .addContainerGap(46, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        try {
            LocalDate desde = LocalDate.parse(txtDesde.getText().trim());
            LocalDate hasta = LocalDate.parse(txtHasta.getText().trim());
            
            List<IngresoDiarioDTO> lista = con.listarIngresosDiarios(desde, hasta);
            DefaultTableModel dt = (DefaultTableModel) tablaIngresos.getModel();
            dt.setRowCount(0);
            
            int totalAlquileres = 0;
            int totalMinutos = 0;
            BigDecimal totalIngresos = BigDecimal.ZERO;
            
            for(IngresoDiarioDTO i:lista){
                Object [] o = {
                    i.getFecha(), i.getCantidadAlquileres(), formatearTiempo(i.getMinutosContratados()),i.getIngresoTotal()
                };
                dt.addRow(o);
                
                totalAlquileres += i.getCantidadAlquileres();
                totalMinutos += i.getMinutosContratados();
                totalIngresos = totalIngresos.add(i.getIngresoTotal());
            }
            
            lblTotalAlquileres.setText("Alquileres: "+ totalAlquileres);
            lblTiempoTotal.setText("Tiempo contratado: "+ formatearTiempo(totalMinutos));
            lblIngresoTotal.setText(String.format("Ingreso total: S/ %.2f", totalIngresos));
            
            if (lista.isEmpty()){
                JOptionPane.showMessageDialog(this,"No se registraron alquileres en el período seleccionado","Error de selección", JOptionPane.WARNING_MESSAGE);
            }
        } catch (DateTimeException ex){
            JOptionPane.showMessageDialog(this, "Ingresa las fechas con el formato AAAA-MM-DD. Ejemplo: 2026-11-29");
        } catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al ingresar datos", JOptionPane.WARNING_MESSAGE);
        } catch (ErrorBaseDatosException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error en la base de datos", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnConsultarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConsultar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblIngresoTotal;
    private javax.swing.JLabel lblTiempoTotal;
    private javax.swing.JLabel lblTotalAlquileres;
    private javax.swing.JTable tablaIngresos;
    private javax.swing.JTextField txtDesde;
    private javax.swing.JTextField txtHasta;
    // End of variables declaration//GEN-END:variables
}

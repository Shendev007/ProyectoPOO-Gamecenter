
package vista.panels;

import controlador.ControladorReporte;
import java.awt.Dimension;
import java.math.BigDecimal;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.dto.IngresoDiarioDTO;
import modelo.dto.UsoMaquinaDTO;
import org.jfree.chart.*;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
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
    
    public void mostrarGraficoUso(List<UsoMaquinaDTO> m){
        DefaultCategoryDataset datos = new DefaultCategoryDataset();
        
        for(UsoMaquinaDTO maquina:m){
            double horas = maquina.getMinutosContratados() / 60.0;
            datos.addValue(horas, "Horas contratadas", maquina.getNombreMaquina());
        }
        
        JFreeChart grafico = ChartFactory.createBarChart("", "Máquina", "Horas contratadas", datos, 
                PlotOrientation.HORIZONTAL, false, true, false);
        grafico.getCategoryPlot().setNoDataMessage("No hay máqinas registradas.");
        
        ChartPanel panelGrafico = new ChartPanel(grafico);
        int alto = Math.max(240, 80 + m.size() * 36);
        panelGrafico.setPreferredSize(new Dimension(560, alto));
        
        scrollUsoMaquinas.setViewportView(panelGrafico);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtDesde = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtHasta = new javax.swing.JTextField();
        btnConsultar = new javax.swing.JButton();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaIngresos = new javax.swing.JTable();
        lblTotalAlquileres = new javax.swing.JLabel();
        lblTiempoTotal = new javax.swing.JLabel();
        lblIngresoTotal = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        scrollUsoMaquinas = new javax.swing.JScrollPane();

        setBackground(new java.awt.Color(70, 105, 140));

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 48)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("REPORTES DE ALQUILERES");

        jLabel7.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel7.setText("Desde");

        txtDesde.setBackground(new java.awt.Color(32, 48, 64));
        txtDesde.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        txtDesde.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtDesde.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        jLabel8.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel8.setText("Hasta");

        txtHasta.setBackground(new java.awt.Color(32, 48, 64));
        txtHasta.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        txtHasta.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtHasta.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        btnConsultar.setBackground(new java.awt.Color(32, 48, 64));
        btnConsultar.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnConsultar.setText("Consultar");
        btnConsultar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        btnConsultar.addActionListener(this::btnConsultarActionPerformed);

        jTabbedPane1.setBackground(new java.awt.Color(32, 48, 64));
        jTabbedPane1.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N

        jPanel1.setBackground(new java.awt.Color(70, 105, 140));
        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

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
        jScrollPane2.setViewportView(tablaIngresos);

        lblTotalAlquileres.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        lblTotalAlquileres.setText("Alquileres:");

        lblTiempoTotal.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        lblTiempoTotal.setText("Tiempo contratado:");

        lblIngresoTotal.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        lblIngresoTotal.setText("Total:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblTotalAlquileres, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblTiempoTotal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(lblIngresoTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 770, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(12, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTotalAlquileres)
                    .addComponent(lblTiempoTotal)
                    .addComponent(lblIngresoTotal))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Ingresos diarios", jPanel1);

        jPanel2.setBackground(new java.awt.Color(70, 105, 140));
        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));

        jLabel2.setFont(new java.awt.Font("Dubai", 1, 36)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Horas Contratadas por Máquina");

        scrollUsoMaquinas.setBackground(new java.awt.Color(52, 78, 105));
        scrollUsoMaquinas.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(32, 48, 64), 1, true));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 785, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(scrollUsoMaquinas, javax.swing.GroupLayout.PREFERRED_SIZE, 771, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scrollUsoMaquinas, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Uso por máquina", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addComponent(txtDesde, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addComponent(txtHasta, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 799, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtDesde, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(txtHasta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnConsultar))
                .addGap(18, 18, 18)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 428, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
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
            
            List<UsoMaquinaDTO> m = con.listarUsoPorMaquina(desde, hasta);
            
            lblTotalAlquileres.setText("Alquileres: "+ totalAlquileres);
            lblTiempoTotal.setText("Tiempo contratado: "+ formatearTiempo(totalMinutos));
            lblIngresoTotal.setText(String.format("Total: S/ %.2f", totalIngresos));
            
            //RETORNA LOS GRÁFICOS CREADOS CON JFreeChart
            mostrarGraficoUso(m);
            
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
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblIngresoTotal;
    private javax.swing.JLabel lblTiempoTotal;
    private javax.swing.JLabel lblTotalAlquileres;
    private javax.swing.JScrollPane scrollUsoMaquinas;
    private javax.swing.JTable tablaIngresos;
    private javax.swing.JTextField txtDesde;
    private javax.swing.JTextField txtHasta;
    // End of variables declaration//GEN-END:variables
}

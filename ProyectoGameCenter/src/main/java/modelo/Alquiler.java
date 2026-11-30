
package modelo;

import java.time.LocalDateTime;

public class Alquiler {
    
    private String id_alquiler;
    private Cliente clienteAlquiler;
    private Maquina maquinaAlquiler;
    private LocalDateTime fecha_hora_inicio;
    private int duracion;
    private double importe_pagado;
    private String estado_alquiler = "Activo";
    
    
    public LocalDateTime calcularFechaHoraFin(){
        return fecha_hora_inicio.plusMinutes(duracion);
    }
    
    public double calcularImporte(){
        double tarifaHora = maquinaAlquiler.getTipo().getTarifa_hora();
        double subtotal = tarifaHora*duracion/60.0;
        
        double total = clienteAlquiler.calcularTotalFinal(subtotal);
        return Math.round(total*100.0)/100.0;
    }

    public String getId_alquiler() {
        return id_alquiler;
    }

    public void setId_alquiler(String id_alquiler) {
        this.id_alquiler = id_alquiler;
    }

    public Cliente getClienteAlquiler() {
        return clienteAlquiler;
    }

    public void setClienteAlquiler(Cliente clienteAlquiler) {
        this.clienteAlquiler = clienteAlquiler;
    }

    public Maquina getMaquinaAlquiler() {
        return maquinaAlquiler;
    }

    public void setMaquinaAlquiler(Maquina maquinaAlquiler) {
        this.maquinaAlquiler = maquinaAlquiler;
    }

    public LocalDateTime getFecha_hora_inicio() {
        return fecha_hora_inicio;
    }

    public void setFecha_hora_inicio(LocalDateTime fecha_hora_inicio) {
        this.fecha_hora_inicio = fecha_hora_inicio;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public double getImporte_pagado() {
        return importe_pagado;
    }

    public void setImporte_pagado(double importe_pagado) {
        this.importe_pagado = importe_pagado;
    }

    public String getEstado_alquiler() {
        return estado_alquiler;
    }
    
    public void setEstado_alquiler(String estado_alquiler) {
        this.estado_alquiler = estado_alquiler;
    }    
}

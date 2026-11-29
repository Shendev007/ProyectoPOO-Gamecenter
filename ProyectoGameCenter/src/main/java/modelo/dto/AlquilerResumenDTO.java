
package modelo.dto;

import java.time.LocalDateTime;

public class AlquilerResumenDTO {
    
    private String id_alquiler;
    private String nombre_cliente;
    private String nombre_maquina;
    private LocalDateTime fecha_hora_inicio;
    private int duracion;
    private double importe_pagado;
    private String estado_alquiler;

    public String getId_alquiler() {
        return id_alquiler;
    }

    public void setId_alquiler(String id_alquiler) {
        this.id_alquiler = id_alquiler;
    }

    public String getNombre_cliente() {
        return nombre_cliente;
    }

    public void setNombre_cliente(String nombre_cliente) {
        this.nombre_cliente = nombre_cliente;
    }

    public String getNombre_maquina() {
        return nombre_maquina;
    }

    public void setNombre_maquina(String nombre_maquina) {
        this.nombre_maquina = nombre_maquina;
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

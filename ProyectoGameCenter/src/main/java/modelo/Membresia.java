
package modelo;

import java.time.LocalDate;

public class Membresia {
    
    private Cliente cliente;
    private LocalDate fechaInicio;
    private LocalDate fechaVencimiento;
    private double porcentajeDescuento;

    public Membresia(Cliente cliente, LocalDate fechaInicio, LocalDate fechaVencimiento, double porcentajeDescuento) {
        
        if (cliente == null || cliente.getId_cliente() == null || cliente.getId_cliente().isBlank()){
            throw new IllegalArgumentException("Debe seleccionar un cliente registrado.");
        }
        if (fechaInicio == null || fechaVencimiento == null){
            throw new IllegalArgumentException("Debe ingresar las fechas de inicio y vencimiento.");
        }
        if (fechaVencimiento.isBefore(fechaInicio)){
            throw new IllegalArgumentException("El vencimiento debe ser igual o posterior al inicio.");
        }
        if(!(porcentajeDescuento > 0 && porcentajeDescuento < 100)){
            throw new IllegalArgumentException("El descuento debe ser mayor que 0 y menor que 100.");
        }
      
        this.cliente = cliente;
        this.fechaInicio = fechaInicio;
        this.fechaVencimiento = fechaVencimiento;
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }
}

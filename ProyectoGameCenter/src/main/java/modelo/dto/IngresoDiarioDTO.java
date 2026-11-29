
package modelo.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class IngresoDiarioDTO {
    
    private LocalDate fecha;
    private int cantidadAlquileres;
    private int minutosContratados;
    private BigDecimal ingresoTotal;

    public BigDecimal getIngresoTotal() {
        return ingresoTotal;
    }

    public void setIngresoTotal(BigDecimal ingresoTotal) {
        this.ingresoTotal = ingresoTotal;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getCantidadAlquileres() {
        return cantidadAlquileres;
    }

    public void setCantidadAlquileres(int cantidadAlquileres) {
        this.cantidadAlquileres = cantidadAlquileres;
    }

    public int getMinutosContratados() {
        return minutosContratados;
    }

    public void setMinutosContratados(int minutosContratados) {
        this.minutosContratados = minutosContratados;
    }
}

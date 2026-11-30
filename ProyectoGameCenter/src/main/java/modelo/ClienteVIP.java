
package modelo;

public class ClienteVIP extends Cliente {
    
    private double porcentajeDescuento;
    
    public ClienteVIP(double porcentajeDescuento){
        if(!(porcentajeDescuento > 0 && porcentajeDescuento < 100)){
            throw new IllegalArgumentException("El porcentaje de descuento debe ser mayor que 0 y menor que 100.");
        }
        this.porcentajeDescuento=porcentajeDescuento;
    }
    
    @Override
    public double calcularTotalFinal(double subtotal){
        return subtotal * (1 - porcentajeDescuento / 100.0);
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public void setPorcentajeDescuento(double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }
    
}

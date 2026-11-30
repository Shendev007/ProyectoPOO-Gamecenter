
package modelo;

public class ClienteRegular extends Cliente {
    
    @Override
    public double calcularTotalFinal(double subtotal){
        return subtotal;
    }
}

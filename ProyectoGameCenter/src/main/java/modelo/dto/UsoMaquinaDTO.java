
package modelo.dto;

public class UsoMaquinaDTO {
    
    private String nombreMaquina;
    private int cantidadAlquileres;
    private int minutosContratados;

    public String getNombreMaquina() {
        return nombreMaquina;
    }

    public void setNombreMaquina(String nombreMaquina) {
        this.nombreMaquina = nombreMaquina;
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

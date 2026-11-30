
package modelo;

import java.util.*;

public class Equipo {
    
    private String id_equipo;
    private String nombre_equipo;
    private List<Cliente> integrantes;

    public String getId_equipo() {
        return id_equipo;
    }

    public void setId_equipo(String id_equipo) {
        this.id_equipo = id_equipo;
    }

    public String getNombre_equipo() {
        return nombre_equipo;
    }

    //SE DECLARA LA RESTRICCIÓN PARA LLAMAR AL setNombre_equipo
    public void setNombre_equipo(String nombre_equipo) {
        if (nombre_equipo == null || nombre_equipo.isBlank()) {
            throw new IllegalArgumentException("Ingresa el nombre del equipo.");
        }
        
        String nombre = nombre_equipo.trim();
        if (nombre.length() > 60) {
            throw new IllegalArgumentException("El nombre del equipo puede tener hasta 60 caracteres.");
        }
        this.nombre_equipo = nombre_equipo;
    }
    
    public List<Cliente> getIntegrantes() {
        return integrantes;
    }

    //SE DECLARA LA RESTRICCIÓN PARA LLAMAR AL setIntegrantes
    public void setIntegrantes(List<Cliente> integrantes) {
        if (integrantes == null || integrantes.size() != 5) {
            throw new IllegalArgumentException("El equipo debe tener exactamente 5 integrantes.");
        }
        
        List<String> idsSeleccionados = new ArrayList<>();
        
        for (Cliente c : integrantes) {
            if (c == null || c.getId_cliente() == null || c.getId_cliente().isBlank()) {
                throw new IllegalArgumentException("Cada integrante debe ser un cliente registrado.");
            }
            
            String id = c.getId_cliente();
            if (idsSeleccionados.contains(id)) {
                throw new IllegalArgumentException("Un cliente solo puede aparecer una vez en el equipo.");
            }
            idsSeleccionados.add(id);
        }
        this.integrantes = integrantes;
    }
}

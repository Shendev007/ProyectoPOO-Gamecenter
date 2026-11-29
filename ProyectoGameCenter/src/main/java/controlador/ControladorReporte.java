
package controlador;

import java.sql.*;
import java.util.*;
import utilitario.*;
import java.time.LocalDate;
import modelo.dto.IngresoDiarioDTO;

public class ControladorReporte {
    
    public List<IngresoDiarioDTO> listarIngresosDiarios(LocalDate desde, LocalDate hasta){
        if(desde == null || hasta == null){
            throw new IllegalArgumentException("Ingresa ambas fechas.");
        } if (desde.isAfter(hasta)){
            throw  new IllegalArgumentException("La fecha inicial debe ser anterior o igual a la fecha final.");
        }
        
        String sql = "SELECT DATE(fecha_hora_inicio) AS fecha, "
                   + "COUNT(*) AS cantidad_alquileres, "
                   + "SUM(duracion) AS minutos_contratados, "
                   + "SUM(importe_pagado) AS ingreso_total "
                   + "FROM Alquiler "
                   + "WHERE fecha_hora_inicio >= ? AND fecha_hora_inicio < ? "
                   + "GROUP BY DATE(fecha_hora_inicio) "
                   + "ORDER BY fecha";
        List<IngresoDiarioDTO> lista = new ArrayList<>();
        try (Connection cn = Conexion.conectar()){
            PreparedStatement st = cn.prepareStatement(sql);
            st.setObject(1, desde);
            st.setObject(2, hasta.plusDays(1));
            ResultSet rs = st.executeQuery();
            while (rs.next()){
                IngresoDiarioDTO i = new IngresoDiarioDTO();
                i.setFecha(rs.getDate(1).toLocalDate());
                i.setCantidadAlquileres(rs.getInt(2));
                i.setMinutosContratados(rs.getInt(3));
                i.setIngresoTotal(rs.getBigDecimal(4));
                lista.add(i);
            }
            
        } catch (SQLException ex) {
            throw new ErrorBaseDatosException("Error en la base de datos al consultar los ingresos por alquileres", ex);
        }
        return lista;
    } 
}

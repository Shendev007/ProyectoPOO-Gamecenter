
package controlador;

import java.sql.*;
import java.util.*;
import utilitario.*;
import java.time.LocalDate;
import modelo.dto.IngresoDiarioDTO;
import modelo.dto.UsoMaquinaDTO;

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
    
    public List<UsoMaquinaDTO> listarUsoPorMaquina(LocalDate desde, LocalDate hasta) {
        if (desde == null || hasta == null || desde.isAfter(hasta)) {
            throw new IllegalArgumentException("Verifica el período seleccionado.");
        }
        String sql = "SELECT m.nombre_maquina, "
                   + "COUNT(a.id_alquiler) AS cantidad_alquileres, "
                   + "COALESCE(SUM(a.duracion), 0) AS minutos_contratados "
                   + "FROM Maquina m "
                   + "LEFT JOIN Alquiler a ON a.id_maquina = m.id_maquina "
                   + "AND a.fecha_hora_inicio >= ? AND a.fecha_hora_inicio < ? "
                   + "GROUP BY m.id_maquina, m.nombre_maquina "
                   + "ORDER BY minutos_contratados DESC, m.nombre_maquina, m.id_maquina";
        
        List<UsoMaquinaDTO> lista = new ArrayList<>();
        try (Connection cn = Conexion.conectar()){
            PreparedStatement st = cn.prepareStatement(sql);
            st.setObject(1, desde);
            st.setObject(2, hasta.plusDays(1));
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                UsoMaquinaDTO u = new UsoMaquinaDTO();
                u.setNombreMaquina(rs.getString(1));
                u.setCantidadAlquileres(rs.getInt(2));
                u.setMinutosContratados(rs.getInt(3));
                lista.add(u);
            }
        } catch (SQLException ex){
            throw new ErrorBaseDatosException("Error en la base de datos al consukltar el uso por máquina", ex);
        }
        return lista;
    }
}


package controlador;

import modelo.Alquiler;
import modelo.TipoMaquina;
import modelo.Maquina;
import modelo.dto.AlquilerResumenDTO;
import utilitario.*;
import java.util.*;
import java.sql.*;
import java.time.LocalDateTime;

public class ControladorAlquiler {
    
    public List<Maquina> listarMaquinasDisponibles(){
        List<Maquina> lista = new ArrayList<>();
        //CONSULTA LAS MÁQUINAS HABILITADAS Y QUE NO ESTÉN EN ALQUILER
        String sql = "SELECT m.id_maquina, m.nombre_maquina, m.estado_maquina, "
                   + "t.id_tipo, t.nombre_tipo, t.tarifa_hora "
                   + "FROM Maquina m "
                   + "JOIN TipoMaquina t ON m.id_tipo = t.id_tipo "
                   + "WHERE m.estado_maquina = 'Habilitada' "
                   + "AND NOT EXISTS ("
                   + "SELECT 1 FROM Alquiler a "
                   + "WHERE a.id_maquina = m.id_maquina "
                   + "AND a.estado_alquiler = 'Activo') "
                   + "ORDER BY m.id_maquina";
        try (Connection cn = Conexion.conectar()){
            PreparedStatement st = cn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()){
                //INGRESA EL TIPO DE MÁQUINA Y SUS ATRIBUTOS EN UNA MÁQUINA NUEVA
                TipoMaquina t = new TipoMaquina();
                t.setId_tipo(rs.getString(4));
                t.setNombre_tipo(rs.getString(5));
                t.setTarifa_hora(rs.getDouble(6));       
                Maquina m = new Maquina();
                m.setId_maquina(rs.getString(1));
                m.setNombre_maquina(rs.getString(2));
                m.setEstado_maquina(rs.getString(3));
                m.setTipo(t);
                lista.add(m);
            }
        } catch (SQLException ex) {
            throw new ErrorBaseDatosException("Error en la base de datos al listar las máquinas disponibles", ex);
        }
        return lista;
    }
    
    public void registrarAlquiler(Alquiler a){
        //REGISTRA UN ALQUILER SOLO CUANDO UNA MÁQUINA ESTÉ HABILITADA, Y LA MÁQUINA Y EL CLIENTE NO TENGAN UN ALQUILER ACTIVO
        String sql = "INSERT INTO Alquiler "
                   + "(id_cliente, id_maquina, fecha_hora_inicio, duracion, importe_pagado) "
                   + "SELECT ?, m.id_maquina, ?, ?, ? "
                   + "FROM Maquina m "
                   + "WHERE m.id_maquina = ? "
                   + "AND m.estado_maquina = 'Habilitada' "
                   + "AND NOT EXISTS ("
                   + "SELECT 1 FROM Alquiler a "
                   + "WHERE a.id_maquina = m.id_maquina "
                   + "AND a.estado_alquiler = 'Activo') "
                   + "AND NOT EXISTS ("
                   + "SELECT 1 FROM Alquiler a "
                   + "WHERE a.id_cliente = ? "
                   + "AND a.estado_alquiler = 'Activo') ";
        try (Connection cn = Conexion.conectar()){
            PreparedStatement st = cn.prepareStatement(sql);
            st.setString(1, a.getClienteAlquiler().getId_cliente());
            st.setObject(2, a.getFecha_hora_inicio());
            st.setInt(3, a.getDuracion());
            st.setDouble(4, a.getImporte_pagado());
            st.setString(5, a.getMaquinaAlquiler().getId_maquina());
            st.setString(6, a.getClienteAlquiler().getId_cliente());
            //EJECUTA LA CONSULTA Y VALIDA LAS FILAS AFECTADAS
            if(st.executeUpdate()==0){
                throw new IllegalArgumentException("No se registró el alquiler. Verifica que la máquina "
                        + "esté disponible y que el cliente no tenga otro alquiler activo.");
            }
        } catch (SQLException ex) {
            throw new ErrorBaseDatosException("Error en la base de datos al registrar el alquiler.", ex);
        }
    }
    
    public void terminarAlquiler(String idAlquiler){
        String sql = "UPDATE Alquiler "
                   + "SET estado_alquiler = 'Concluido' "
                   + "WHERE id_alquiler = ? AND estado_alquiler = 'Activo'";
        try (Connection cn = Conexion.conectar()){
            PreparedStatement st = cn.prepareStatement(sql);
            st.setString(1, idAlquiler);
            
            int filas = st.executeUpdate();
            if(filas == 0){
                throw new IllegalStateException("El alquiler seleccionado ya terminó o no existe.");
            }
        } catch (SQLException ex) {
            throw new ErrorBaseDatosException("Error al terminar el alquiler", ex);
        }
    }
    
    public List<AlquilerResumenDTO> listarAlquileresActivos(){
        List<AlquilerResumenDTO> lista = new ArrayList<>();
        String sql = "SELECT a.id_alquiler, c.nombre_cliente, m.nombre_maquina, "
                   + "a.fecha_hora_inicio, a.duracion, a.importe_pagado, a.estado_alquiler "
                   + "FROM Alquiler a "
                   + "JOIN Cliente c ON a.id_cliente = c.id_cliente "
                   + "JOIN Maquina m ON a.id_maquina = m.id_maquina "
                   + "WHERE a.estado_alquiler = 'Activo' "
                   + "ORDER BY a.fecha_hora_inicio, a.id_alquiler";
        try (Connection cn = Conexion.conectar()){
            PreparedStatement st = cn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                AlquilerResumenDTO r = new AlquilerResumenDTO();
                r.setId_alquiler(rs.getString(1));
                r.setNombre_cliente(rs.getString(2));
                r.setNombre_maquina(rs.getString(3));
                r.setFecha_hora_inicio(rs.getTimestamp(4).toLocalDateTime());
                r.setDuracion(rs.getInt(5));
                r.setImporte_pagado(rs.getDouble(6));
                r.setEstado_alquiler(rs.getString(7));
                lista.add(r);
            }
        } catch (SQLException ex) {
            throw new ErrorBaseDatosException("Error en la base de datos al listar los alquileres activos.", ex);
        }
        return lista;
    }
    
    public List<AlquilerResumenDTO> listarAlquileresHistoricos(){
        List<AlquilerResumenDTO> lista = new ArrayList<>();
        String sql = "SELECT a.id_alquiler, c.nombre_cliente, m.nombre_maquina, "
                   + "a.fecha_hora_inicio, a.duracion, a.importe_pagado, a.estado_alquiler "
                   + "FROM Alquiler a "
                   + "JOIN Cliente c ON a.id_cliente = c.id_cliente "
                   + "JOIN Maquina m ON a.id_maquina = m.id_maquina "
                   + "ORDER BY a.fecha_hora_inicio DESC, a.id_alquiler DESC";
        try (Connection cn = Conexion.conectar()){
            PreparedStatement st = cn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                AlquilerResumenDTO r = new AlquilerResumenDTO();
                r.setId_alquiler(rs.getString(1));
                r.setNombre_cliente(rs.getString(2));
                r.setNombre_maquina(rs.getString(3));
                r.setFecha_hora_inicio(rs.getTimestamp(4).toLocalDateTime());
                r.setDuracion(rs.getInt(5));
                r.setImporte_pagado(rs.getDouble(6));
                r.setEstado_alquiler(rs.getString(7));
                lista.add(r);
            }
        } catch (SQLException ex) {
            throw new ErrorBaseDatosException("Error en la base de datos al listar el historial de alquileres", ex);
        }
        return lista;
    }
    
    public void concluirAlquileresVencidos(){
        //CONCLUYE AUTOMÁTICAMENTE LOS ALQUILERES CUANDO TERMINE EL TIEMPO
        String sql = "UPDATE Alquiler "
                   + "SET estado_alquiler = 'Concluido' "
                   + "WHERE estado_alquiler = 'Activo' "
                   + "AND DATE_ADD(fecha_hora_inicio, INTERVAL duracion MINUTE) <= ?";
        try (Connection cn = Conexion.conectar()){
            PreparedStatement st = cn.prepareStatement(sql);
            st.setObject(1, LocalDateTime.now());
            st.executeUpdate();
        } catch (SQLException ex) {
            throw new ErrorBaseDatosException("Error en la base de datos al concluir los alquileres vencidos", ex);
        }
    }
}

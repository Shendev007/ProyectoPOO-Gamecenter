
package controlador;

import java.sql.*;
import java.util.*;
import modelo.Cliente;
import modelo.Equipo;
import utilitario.*;

public class ControladorEquipo {
    
    public void registrarEquipo(Equipo e){
        //CONSULTA EN LA QUE SE CREA EL EQUIPO (TABLA Equipo).
        String sqlEquipo = "INSERT INTO Equipo (nombre_equipo) VALUES (?)";
        
        //CONSULTA QUE RECUPERA EL ID DEL ÚLTIMO EQUIPO
        String sqlId = "SELECT CONCAT('E', LPAD(ultimo_numero, "
                     + "GREATEST(4, CHAR_LENGTH(ultimo_numero)), '0')) AS id_equipo "
                     + "FROM ContadorId WHERE tabla = 'Equipo'";
        
        //CONSULTA QUE INGRESA MIEMBROS AL EQUIPO (TABLA Miembro_Equipo).
        String sqlMiembro = "INSERT INTO MiembroEquipo (id_equipo, id_cliente) "
                          + "VALUES (?, ?)";
        
        try (Connection cn = Conexion.conectar()) {
            cn.setAutoCommit(false);
           
            try {
                //Registrar equipo
                PreparedStatement st1 = cn.prepareStatement(sqlEquipo);
                st1.setString(1, e.getNombre_equipo());
                st1.executeUpdate();
            
                //Obtener ID
                String idEquipo;
                PreparedStatement st2 = cn.prepareStatement(sqlId);
                ResultSet rs = st2.executeQuery();
                if(!rs.next()){
                   throw new SQLException("No se encontró el contador de equipos.");
                }
                idEquipo=rs.getString("id_equipo");
            
                //Vincular clientes con el equipo creado
                PreparedStatement st3 = cn.prepareStatement(sqlMiembro);
                st3.setString(1, idEquipo);
                for(Cliente c:e.getIntegrantes()){
                    st3.setString(2,c.getId_cliente());
                    st3.executeUpdate();
                }
            
                cn.commit();
                e.setId_equipo(idEquipo);
                
                } catch (SQLException | RuntimeException ex) {
                    cn.rollback();
                    throw ex;
            }  
            
        } catch (SQLException ex){
            throw new ErrorBaseDatosException("Error en la base de datos al registrar el equipo", ex);
        }
    }
    
    public List<Equipo> listarEquipos() {
        List<Equipo> equipos = new ArrayList<>();
        String sql = "SELECT e.id_equipo, e.nombre_equipo, "
                   + "c.id_cliente, c.dni, c.nombre_cliente, c.telefono, c.nametag "
                   + "FROM Equipo e "
                   + "JOIN MiembroEquipo me ON me.id_equipo = e.id_equipo "
                   + "JOIN Cliente c ON c.id_cliente = me.id_cliente "
                   + "ORDER BY e.nombre_equipo, e.id_equipo, c.nombre_cliente, c.id_cliente";
        
        try(Connection cn = Conexion.conectar()){
            PreparedStatement st = cn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            
            
            boolean hayFila = rs.next();
            
            while(hayFila){
                String idEquipo = rs.getString("id_equipo");
                String nombreEquipo = rs.getString("nombre_equipo");
                List<Cliente> jugadores = new ArrayList<>();
                
                do {
                    Cliente c = new Cliente();
                    c.setId_cliente(rs.getString("id_cliente"));
                    c.setDni(rs.getString("dni"));
                    c.setNombre(rs.getString("nombre_cliente"));
                    c.setTelefono(rs.getString("telefono"));
                    c.setNametag(rs.getString("nametag"));
                    jugadores.add(c);
                
                    hayFila = rs.next();
                } while (hayFila&& idEquipo.equals(rs.getString("id_equipo")));
                
                Equipo e = new Equipo();
                e.setId_equipo(idEquipo);
                e.setNombre_equipo(nombreEquipo);
                e.setIntegrantes(jugadores);
                equipos.add(e);
            }
            
        } catch (SQLException ex) {
            throw new ErrorBaseDatosException("Error en la base de datos al listar los equipos.", ex);
        }
        return equipos;
    }
    
    public void modificarEquipo(Equipo equipo) {
        String sqlBuscar = "SELECT id_equipo FROM Equipo "
                         + "WHERE id_equipo = ? FOR UPDATE";
        
        String sqlNombre = "UPDATE Equipo SET nombre_equipo = ? "
                         + "WHERE id_equipo = ?";
        
        String sqlQuitar = "DELETE FROM MiembroEquipo WHERE id_equipo = ?";
        
        String sqlAgregar = "INSERT INTO MiembroEquipo (id_equipo, id_cliente) "
                          + "VALUES (?, ?)";
        
       /* try (Connection cn = Conexion.conectar()) {
            cn.setAutoCommit(false);
            
            try {
                String idEquipo = equipo.getId_equipo();
                
                PreparedStatement st = cn.prepareStatement(sqlBuscar);
                st.setString(1, id);
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }
    */}
}

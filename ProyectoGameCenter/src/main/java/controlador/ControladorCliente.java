
package controlador;

import java.math.BigDecimal;
import modelo.Cliente;
import modelo.ClienteRegular;
import modelo.ClienteVIP;
import utilitario.*;
import java.util.*;
import java.sql.*;

public class ControladorCliente {
    
    public List<Cliente> listarClientes(){
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT c.id_cliente, c.dni, c.nombre_cliente, c.telefono, "
                   + "c.nametag, m.porcentaje_descuento "
                   + "FROM Cliente c "
                   + "LEFT JOIN Membresia m ON m.id_cliente = c.id_cliente "
                   + "AND CURRENT_DATE BETWEEN m.fecha_inicio AND m.fecha_vencimiento";
        try (Connection cn = Conexion.conectar()){
            PreparedStatement st = cn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                BigDecimal descuento = rs.getBigDecimal("porcentaje_descuento");
                Cliente c;
                
                if(descuento == null){
                    c = new ClienteRegular();
                } else {
                    c = new ClienteVIP(descuento.doubleValue());
                }

                c.setId_cliente(rs.getString("id_cliente"));
                c.setDni(rs.getString("dni"));
                c.setNombre(rs.getString("nombre_cliente"));
                c.setTelefono(rs.getString("telefono"));
                c.setNametag(rs.getString("nametag"));
                lista.add(c);
            }
        } catch (SQLException ex) {
            throw new ErrorBaseDatosException("Error en la base de datos al listar los clientes", ex);
        }
        return lista;
    }
    
    public Cliente buscarPorDni(String dni){
        Cliente c = null;
        String sql = "SELECT c.id_cliente, c.dni, c.nombre_cliente, "
                   + "c.telefono, c.nametag, m.porcentaje_descuento "
                   + "FROM Cliente c "
                   + "LEFT JOIN Membresia m ON m.id_cliente = c.id_cliente "
                   + "AND CURRENT_DATE BETWEEN m.fecha_inicio AND m.fecha_vencimiento "
                   + "WHERE c.dni = ?";
        try(Connection cn = Conexion.conectar()) {      
            PreparedStatement st = cn.prepareStatement(sql);
            st.setString(1, dni);
            ResultSet rs = st.executeQuery();
            if(rs.next()){
                BigDecimal descuento = rs.getBigDecimal("porcentaje_descuento");
                
                if(descuento == null){
                    c = new ClienteRegular();
                } else {
                    c = new ClienteVIP(descuento.doubleValue());
                }

                c.setId_cliente(rs.getString("id_cliente"));
                c.setDni(rs.getString("dni"));
                c.setNombre(rs.getString("nombre_cliente"));
                c.setTelefono(rs.getString("telefono"));
                c.setNametag(rs.getString("nametag"));
            }
        } catch (SQLException ex){
            throw new ErrorBaseDatosException("Error en la base de datos al buscar el cliente por DNI", ex);
        }
        return c;
    }
    
    public void registrarCliente (Cliente c){
        String sql = "INSERT INTO Cliente(dni, nombre_cliente, telefono, nametag) "
                   + "VALUES (?,?,?,?)";
        try(Connection cn = Conexion.conectar()){
            PreparedStatement st = cn.prepareStatement(sql);
            st.setString(1,c.getDni());
            st.setString(2,c.getNombre());
            st.setString(3,c.getTelefono());
            st.setString(4,c.getNametag());
            st.executeUpdate();
        } catch (SQLException ex) {
            throw new ErrorBaseDatosException("Error en la base de datos al registrar un cliente", ex);
        }
    }
    
    public void modificarCliente (Cliente c){
        String sql = "UPDATE Cliente "
                   + "SET dni = ?, nombre_cliente = ?, telefono = ?, nametag = ? "
                   + "WHERE id_cliente = ?";
        try(Connection cn = Conexion.conectar()){
            PreparedStatement st = cn.prepareStatement(sql);
            st.setString(1, c.getDni());
            st.setString(2, c.getNombre());
            st.setString(3, c.getTelefono());
            st.setString(4, c.getNametag());
            st.setString(5, c.getId_cliente());
            st.executeUpdate();
        } catch (SQLException ex) {
            throw new ErrorBaseDatosException("Error en la base de datos al modificar el cliente", ex);
        }
    }
}

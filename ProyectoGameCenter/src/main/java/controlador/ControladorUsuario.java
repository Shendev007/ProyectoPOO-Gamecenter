
package controlador;

import java.sql.*;
import utilitario.*;

public class ControladorUsuario {
    
    public boolean validadAcceso(String usuario, String clave){
        String sql = "SELECT clave_hash FROM Usuario WHERE nombre_usuario = ?";
        
        try (Connection cn = Conexion.conectar()){
            PreparedStatement st = cn.prepareStatement(sql);
            st.setString(1, usuario);
            ResultSet rs = st.executeQuery();
            if(rs.next()){
               String claveGuardada = rs.getString("clave_hash");
               return clave.equals(claveGuardada);
            }
            return false;
            
        } catch (SQLException ex) {
            throw new ErrorBaseDatosException("Error con la base de datos al verificar las credenciales de acceso", ex);
        }
    }
}

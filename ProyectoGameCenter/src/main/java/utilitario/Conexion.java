
package utilitario;

import java.sql.*;

public class Conexion {
    
   /*
    REEMPLAZAR url, usuario, clave POR EL QUE CORRESPONDA
   */
    public static Connection conectar() {
        String url = "jdbc:mysql://localhost:3306/gamecenter";
        String usuario = "root";
        String clave = "4546";
        try {
            Connection cn = DriverManager.getConnection(url, usuario, clave);
            return cn;
        } catch (SQLException ex) {
            throw new ErrorBaseDatosException("Error #"+ex.getErrorCode()+" al conectar con la base de datos",ex);
        }
    }
}

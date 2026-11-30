
package controlador;

import modelo.Membresia;
import java.sql.*;
import utilitario.Conexion;
import utilitario.ErrorBaseDatosException;

public class ControladorMembresia {
    
    public void registrarMembresia(Membresia membresia){
        String sqlCliente = "SELECT id_cliente FROM Cliente "
                          + "WHERE id_cliente = ? FOR UPDATE";

        String sqlCruce = "SELECT 1 FROM Membresia "
                        + "WHERE id_cliente = ? "
                        + "AND fecha_inicio <= ? "
                        + "AND fecha_vencimiento >= ? "
                        + "LIMIT 1";

        String sqlRegistro = "INSERT INTO Membresia "
                           + "(id_cliente, fecha_inicio, fecha_vencimiento, "
                           + "porcentaje_descuento) VALUES (?, ?, ?, ?)";

        String idCliente = membresia.getCliente().getId_cliente();
        Date inicio = Date.valueOf(membresia.getFechaInicio());
        Date vencimiento = Date.valueOf(membresia.getFechaVencimiento());

        try (Connection cn = Conexion.conectar()) {
            cn.setAutoCommit(false);

            try {
                // Coordina los registros simultáneos para un mismo cliente.
                try (PreparedStatement st = cn.prepareStatement(sqlCliente)) {
                    st.setString(1, idCliente);

                    try (ResultSet rs = st.executeQuery()) {
                        if (!rs.next()) {
                            throw new IllegalArgumentException(
                                    "El cliente seleccionado ya no existe.");
                        }
                    }
                }

                // Comprueba si algún período guardado comparte días con el nuevo.
                try (PreparedStatement st = cn.prepareStatement(sqlCruce)) {
                    st.setString(1, idCliente);
                    st.setDate(2, vencimiento);
                    st.setDate(3, inicio);

                    try (ResultSet rs = st.executeQuery()) {
                        if (rs.next()) {
                            throw new IllegalArgumentException(
                                    "El cliente ya tiene una membresía "
                                  + "que coincide con esas fechas.");
                        }
                    }
                }

                // Guarda el período. El trigger genera el id_membresia.
                try (PreparedStatement st = cn.prepareStatement(sqlRegistro)) {
                    st.setString(1, idCliente);
                    st.setDate(2, inicio);
                    st.setDate(3, vencimiento);
                    st.setDouble(4, membresia.getPorcentajeDescuento());
                    st.executeUpdate();
                }

                cn.commit();

            } catch (SQLException | RuntimeException ex) {
                cn.rollback();
                throw ex;
            }

        } catch (SQLException ex) {
            throw new ErrorBaseDatosException("Error en la base de datos al registrar la membresía.", ex);
        }
    }
}

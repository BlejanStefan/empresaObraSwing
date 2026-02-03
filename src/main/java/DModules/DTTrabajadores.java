package DModules;

import DBConexiones.ConexionDB;
import MapeoTablas.Servicio;
import MapeoTablas.Trabajador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author estef
 */
public class DTTrabajadores {

    public String obtenerNombrePorNIF(String nif) {
        String sql = "SELECT NOMBRE FROM TRABAJADORES WHERE NIF = ?";
        String nombre = null;

        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nif);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    nombre = rs.getString("NOMBRE");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener nombre por NIF: " + e.getMessage());
        }
        return nombre;
    }

    public boolean eliminarTrabajador(String nif) {
        String sql = "DELETE FROM TRABAJADORES WHERE NIF = ?";
        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nif);
            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas == 1;
        } catch (SQLException e) {
            System.out.println("Error al eliminar trabajador. Posiblemente tenga servicios asociados: " + e.getMessage());
            return false;
        }
    }

    public boolean modificarTrabajador(Trabajador trabajador) {
        String sql = "UPDATE TRABAJADORES SET NOMBRE = ?, POBLACION = ?, PVP_HORA = ?, TIPO = ? WHERE NIF = ?";
        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, trabajador.getNombre());
            ps.setString(2, trabajador.getPoblacion());
            ps.setInt(3, trabajador.getPvpHora());
            ps.setString(4, String.valueOf(trabajador.getTipo()));
            ps.setString(5, trabajador.getNif());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas == 1;
        } catch (SQLException e) {
            System.out.println("Error al modificar trabajador: " + e.getMessage());
            return false;
        }
    }

    public Trabajador obtenerTrabajadorPorNIF(String nif) {
        String sql = "SELECT NIF, NOMBRE, POBLACION, PVP_HORA, TIPO FROM TRABAJADORES WHERE NIF = ?";
        Trabajador trabajador = null;
        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nif);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    trabajador = new Trabajador(rs.getString("NIF"),
                            null,
                            Integer.parseInt(rs.getString("TIPO")),
                            rs.getString("NOMBRE"),
                            rs.getString("POBLACION"),
                            rs.getInt("PVP_HORA"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener trabajador por NIF: " + e.getMessage());
        }
        return trabajador;
    }

    public boolean insertarTrabajador(Trabajador trabajador) {
        String sql = "INSERT INTO TRABAJADORES (NIF, NOMBRE, POBLACION, PVP_HORA, TIPO) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, trabajador.getNif());
            ps.setString(2, trabajador.getNombre());
            ps.setString(3, trabajador.getPoblacion());
            ps.setInt(4, trabajador.getPvpHora());
            ps.setString(5, String.valueOf(trabajador.getTipo()));

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas == 1;

        } catch (SQLException e) {
            System.out.println("Error al insertar trabajador: " + e.getMessage());
            return false;
        }
    }

    public List<Trabajador> obtenerTodos() {
        String sql = "SELECT NIF, NOMBRE, POBLACION, PVP_HORA, TIPO FROM TRABAJADORES ORDER BY NIF ASC";
        List<Trabajador> trabajadores = new ArrayList<>();
        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Trabajador t = new Trabajador(rs.getString("NIF"),
                        null,
                        Integer.parseInt(rs.getString("TIPO")),
                        rs.getString("NOMBRE"),
                        rs.getString("POBLACION"),
                        rs.getInt("PVP_HORA"));
                trabajadores.add(t);
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener trabajadores: " + e.getMessage());
        }
        return trabajadores;
    }

    public List<Trabajador> QCargaComboTrabajadores() throws SQLException {
        List<Trabajador> arrayTrabajadores = new ArrayList<>();
        String sql = "SELECT NIF,NOMBRE ||\" \"|| substr(NIF,7) as DESCRIPCION, TIPO"
                + " FROM TRABAJADORES ORDER BY NOMBRE ASC";
        try (Connection conTrabajadores = new ConexionDB().getConex(); PreparedStatement statement = conTrabajadores.prepareStatement(sql); ResultSet resultSet = statement.executeQuery()) {
            System.out.println("SQL: " + sql);
            System.out.println("Ejecutada la Query de TRABAJADORES");
            while (resultSet.next()) {
                String nif = resultSet.getString("NIF");
                String descripcion = resultSet.getString("Descripcion");
                int Tipo = resultSet.getInt("TIPO");
                arrayTrabajadores.add(new Trabajador(nif, descripcion, Tipo, null, null, null));
                System.out.println("Valores: " + nif + descripcion);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            Logger.getLogger(DTTrabajadores.class.getName()).log(Level.SEVERE, null, e);
        }
        return arrayTrabajadores;
    }

}

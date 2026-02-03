package DModules;

import DBConexiones.ConexionDB;
import MapeoTablas.Servicio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author estef
 */
public class DTServicios {

    public boolean eliminarServicio(String nif, String codObra, String fecha, String horaInicio) {
        String sql = "DELETE FROM SERVICIOS "
                + "WHERE NIF_TRAB = ? AND COD_OBRAS = ? AND FECHA = ? AND HORA_INICIO = ?";
        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nif);
            ps.setString(2, codObra);
            ps.setString(3, fecha);
            ps.setString(4, horaInicio);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error al eliminar servicio: " + e.getMessage());
            return false;
        }
    }

    public Servicio obtenerServicioPorClave(String nif, String codObra, String fecha, String horaInicio) {
        String sql = "SELECT NIF_TRAB, COD_OBRAS, FECHA, HORA_INICIO, HORA_FIN FROM SERVICIOS "
                + "WHERE NIF_TRAB = ? AND COD_OBRAS = ? AND FECHA = ? AND HORA_INICIO = ?";
        Servicio servicio = null;
        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nif);
            ps.setString(2, codObra);
            ps.setString(3, fecha);
            ps.setString(4, horaInicio);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    servicio = new Servicio(rs.getString("NIF_TRAB"),
                            rs.getString("COD_OBRAS"),
                            rs.getString("FECHA"),
                            rs.getString("HORA_INICIO"),
                            rs.getString("HORA_FIN"));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener servicio por clave: " + e.getMessage());
        }
        return servicio;
    }

    public List<Servicio> obtenerServiciosPorTrabajador(String nif) {
        String sql = "SELECT NIF_TRAB, COD_OBRAS, FECHA, HORA_INICIO, HORA_FIN "
                + "FROM SERVICIOS "
                + "WHERE NIF_TRAB = ?";
        List<Servicio> servicios = new ArrayList<>();
        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nif);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Servicio servicio = new Servicio(
                            rs.getString("NIF_TRAB"),
                            rs.getString("COD_OBRAS"),
                            rs.getString("FECHA"),
                            rs.getString("HORA_INICIO"),
                            rs.getString("HORA_FIN"));
                    servicios.add(servicio);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener servicios por trabajador: " + e.getMessage());
        }
        return servicios;
    }

    public boolean insertarServicio(Servicio servicio) {
        String sql = "INSERT INTO SERVICIOS (NIF_TRAB, COD_OBRAS, FECHA, HORA_INICIO, HORA_FIN) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, servicio.getNifTrabajador());
            ps.setString(2, servicio.getCodObras());
            ps.setString(3, servicio.getFecha());
            ps.setString(4, servicio.getHoraInicio());
            ps.setString(5, servicio.getHoraFin());

            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error al insertar servicio (puede ser clave duplicada o FK inválida): " + e.getMessage());
            return false;
        }
    }

    public List<Object[]> obtenerConflictosDetallados(String nif, String fecha, String hIniNueva, String hFinNueva) {
        String sql
                = "SELECT 1 AS ERROR, 'La hora de INICIO (NUEVA) está comprendida en un intervalo existente' AS MEN_ERROR, HORA_INICIO, HORA_FIN "
                + "FROM SERVICIOS WHERE NIF_TRAB=? AND FECHA=? AND HORA_INICIO <= ? AND HORA_FIN > ? "
                + "UNION "
                + "SELECT 2 AS ERROR, 'La hora de FIN (NUEVA) está comprendida en un intervalo existente' AS MEN_ERROR, HORA_INICIO, HORA_FIN "
                + "FROM SERVICIOS WHERE NIF_TRAB=? AND FECHA=? AND HORA_INICIO < ? AND HORA_FIN >= ? "
                + "UNION "
                + "SELECT 3 AS ERROR, 'Existe un intervalo existente incluido completamente en el nuevo' AS MEN_ERROR, HORA_INICIO, HORA_FIN "
                + "FROM SERVICIOS WHERE NIF_TRAB=? AND FECHA=? AND HORA_INICIO >= ? AND HORA_FIN <= ?";

        List<Object[]> conflictos = new ArrayList<>();

        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nif);
            ps.setString(2, fecha);
            ps.setString(3, hIniNueva);
            ps.setString(4, hIniNueva);

            ps.setString(5, nif);
            ps.setString(6, fecha);
            ps.setString(7, hFinNueva);
            ps.setString(8, hFinNueva);

            ps.setString(9, nif);
            ps.setString(10, fecha);
            ps.setString(11, hIniNueva);
            ps.setString(12, hFinNueva);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Object[] conflicto = new Object[4];
                    conflicto[0] = rs.getInt("ERROR");
                    conflicto[1] = rs.getString("MEN_ERROR");
                    conflicto[2] = rs.getString("HORA_INICIO");
                    conflicto[3] = rs.getString("HORA_FIN");
                    conflictos.add(conflicto);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al chequear conflictos detallados: " + e.getMessage());
        }
        return conflictos;
    }
}

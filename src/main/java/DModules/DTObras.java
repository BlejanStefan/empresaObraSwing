package DModules;

import DBConexiones.ConexionDB;
import MapeoTablas.Obra;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author estef
 */
public class DTObras {
    
    public List<Obra> obtenerObrasParaComboBox(){
        String sql = "SELECT COD_OBRA, DESCRIPCION FROM OBRAS ORDER BY DESCRIPCION ASC";
        List<Obra> obras = new ArrayList<>();
        try (Connection conn = new ConexionDB().getConex();
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {

        while (rs.next()) {
            obras.add(new Obra(rs.getString("COD_OBRA"), rs.getString("DESCRIPCION")));
        }
    } catch (SQLException e) {
        System.err.println("Error al obtener obras para ComboBox: " + e.getMessage());
    }
    return obras;
    }
    
    public boolean modificarObra(Obra obra){
        String sql = "UPDATE OBRAS SET DESCRIPCION = ?, FEC_TERMINA = ? WHERE COD_OBRA = ?";
        try(Connection conn = new ConexionDB().getConex();
                PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, obra.getDescripcion());
        ps.setString(2, obra.getFechaFin()); 
        ps.setString(3, obra.getCodObra());
        int filasAfectadas = ps.executeUpdate();
        return filasAfectadas == 1;
        }catch(SQLException e){
            System.out.println("Error al modificar obra: " + e.getMessage());
            return false;
        }
    }

    public Obra obtenerObraPorCodigo(String codObra) {
        String sql = "SELECT COD_OBRA, DESCRIPCION, FEC_TERMINA FROM OBRAS WHERE COD_OBRA = ?";
        Obra obra = null;
        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codObra);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    obra = new Obra(rs.getString("COD_OBRA"), rs.getString("DESCRIPCION"), rs.getString("FEC_TERMINA"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener obra por código: " + e.getMessage());
        }
        return obra;
    }

    public List<Obra> obtenerTodasObras() {
        String sql = "SELECT COD_OBRA, DESCRIPCION, FEC_TERMINA FROM OBRAS ORDER BY COD_OBRA ASC";
        List<Obra> obras = new ArrayList<>();
        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Obra o = new Obra(rs.getString("COD_OBRA"),
                        rs.getString("DESCRIPCION"),
                        rs.getString("FEC_TERMINA"));
                obras.add(o);
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener obras: " + e.getMessage());
        }
        return obras;
    }

    public boolean insertarObra(Obra obra) {
        String sql = "INSERT INTO OBRAS (COD_OBRA, DESCRIPCION) VALUES (?, ?)";
        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, obra.getCodObra());
            ps.setString(2, obra.getDescripcion());
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas == 1;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean terminarObra(String codObra, String nuevaFecha) {
        String sql = "UPDATE OBRAS SET FEC_TERMINA = ? WHERE COD_OBRA = ?";
        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevaFecha);
            ps.setString(2, codObra);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas == 1;
        } catch (SQLException e) {
            System.out.println("Error al terminar obra: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarObra(String codObra) {
        String sql = "DELETE FROM OBRAS WHERE COD_OBRA = ?";
        try (Connection conn = new ConexionDB().getConex(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codObra);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas == 1;
        } catch (SQLException e) {
            System.out.println("Error al eliminar obra. Posiblemente tenga servicios asociados: " + e.getMessage());
            return false;
        }
        
        }
    }

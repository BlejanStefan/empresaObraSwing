package DBConexiones;

import java.sql.Connection;
import static java.sql.DriverManager.getConnection;
import java.sql.SQLException;

/**
 *
 * @author estef
 */
public class ConexionDB {

    private String strDriver;
    private Connection conex;

    public ConexionDB() throws SQLException {
        System.out.println("Entra en el constructor de ConexionDB");
        strDriver = "jdbc:sqlite:./baseDatos/construcciones.db";
        System.out.println("Se han iniciado las variables del constructor");
        System.out.println("Llamo al metodo setconnection ");

        conex = getConnection(this.strDriver, "", "");
        conex.createStatement().execute("PRAGMA foreign_keys = ON;");
        System.out.println("Existo al conectar la base de datos con la cadena " + strDriver);
    }

    public Connection getConex() {
        return conex;
    }

}

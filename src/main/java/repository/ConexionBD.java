package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL =
            "jdbc:mysql://localhost:3306/creador_personajes_poo?serverTimezone=UTC";
    private static final String USER = "root"; // Setear el usuario que corresponda segun la configuracion de tu cliente en mySQL
    private static final String PASSWORD = "contraseñaejemplo123"; // Setear la contraseña que corresponda segun la configuracion de tu cliente en mySQL

    private ConexionBD() {
    }

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Clase para gestionar la conexión con MariaDB.
 * - Crea la base de datos si no existe.
 * - Devuelve conexiones a bd_clientes_examen.
 */
public class ConexionBD {

    // Cambia el puerto SOLO si tu XAMPP usa otro (por defecto 3306)
    private static final String URL_BASE = "jdbc:mariadb://localhost:3307/";
    private static final String BD = "clientes";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "";

    // Carga del driver MariaDB al cargar la clase
    static {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
            System.out.println("Driver MariaDB cargado correctamente.");
        } catch (ClassNotFoundException e) {
            System.err.println("NO se ha encontrado el driver MariaDB.");
            System.err.println("Asegúrate de haber añadido el .jar del conector a las dependencias del proyecto.");
        }
    }

    /**
     * Devuelve una conexión a la base de datos bd_clientes_examen.
     * Si la BD no existe, la crea antes.
     */
    public static Connection getConexion() {
        try {
            // 1. Conexión al servidor sin especificar base de datos
            try (Connection connServidor = DriverManager.getConnection(URL_BASE, USUARIO, CONTRASENA);
                 Statement stmt = connServidor.createStatement()) {

                String sqlCrearBD = "CREATE DATABASE IF NOT EXISTS " + BD;
                stmt.executeUpdate(sqlCrearBD);
            }

            // 2. Conexión ya a la base de datos concreta
            String urlBD = URL_BASE + BD;
            Connection conexion = DriverManager.getConnection(urlBD, USUARIO, CONTRASENA);
            System.out.println("Conexión a la base de datos " + BD + " establecida correctamente.");
            return conexion;

        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos: " + e.getMessage());
            return null;
        }
    }
}

package dao;

import modelo.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase DAO que se encarga del acceso a datos de la tabla 'clientes'.
 */
public class ClienteDAO {

    /**
     * Crea la tabla 'clientes' si no existe.
     */
    public void crearTablaSiNoExiste() {
        String sql = "CREATE TABLE IF NOT EXISTS clientes (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "nombre VARCHAR(100) NOT NULL, " +
                "apellidos VARCHAR(150) NOT NULL, " +
                "email VARCHAR(150), " +
                "telefono VARCHAR(20), " +
                "direccion VARCHAR(200), " +
                "fecha_registro DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP" +
                ")";

        Connection conn = ConexionBD.getConexion();
        if (conn == null) {
            System.err.println("No se pudo crear la tabla porque no hay conexión.");
            return;
        }

        try (conn; Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Tabla 'clientes' creada o ya existente.");
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla: " + e.getMessage());
        }
    }

    /**
     * Inserta un nuevo cliente (sin fecha_registro, que se pone por defecto).
     */
    public void insertar(Cliente cliente) {
        String sql = "INSERT INTO clientes (nombre, apellidos, email, telefono, direccion) " +
                "VALUES (?, ?, ?, ?, ?)";

        Connection conn = ConexionBD.getConexion();
        if (conn == null) {
            System.err.println("No se pudo insertar cliente porque no hay conexión.");
            return;
        }

        try (conn; PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, cliente.getNombre());
            pstmt.setString(2, cliente.getApellidos());
            pstmt.setString(3, cliente.getEmail());
            pstmt.setString(4, cliente.getTelefono());
            pstmt.setString(5, cliente.getDireccion());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al insertar cliente: " + e.getMessage());
        }
    }

    /**
     * Inserta clientes de prueba en la base de datos.
     */
    public void insertarClientesDePrueba() {
        insertar(new Cliente("Juan", "Pérez", "juan.perez@example.com", "123456789", "Calle Falsa 123"));
        insertar(new Cliente("María", "Gómez", "maria.gomez@example.com", "987654321", "Avenida Siempre Viva 456"));
        insertar(new Cliente("Carlos", "López", "carlos.lopez@example.com", "456123789", "Plaza Mayor 789"));
        insertar(new Cliente("Ana", "Martínez", "ana.martinez@example.com", "321654987", "Calle Luna 101"));
        insertar(new Cliente("Luis", "Hernández", "luis.hernandez@example.com", "789123456", "Calle Sol 202"));
    }

    /**
     * Actualiza un cliente existente por ID.
     */
    public void actualizar(Cliente cliente) {
        String sql = "UPDATE clientes SET nombre = ?, apellidos = ?, email = ?, telefono = ?, direccion = ? " +
                "WHERE id = ?";

        Connection conn = ConexionBD.getConexion();
        if (conn == null) {
            System.err.println("No se pudo actualizar cliente porque no hay conexión.");
            return;
        }

        try (conn; PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, cliente.getNombre());
            pstmt.setString(2, cliente.getApellidos());
            pstmt.setString(3, cliente.getEmail());
            pstmt.setString(4, cliente.getTelefono());
            pstmt.setString(5, cliente.getDireccion());
            pstmt.setInt(6, cliente.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar cliente: " + e.getMessage());
        }
    }

    /**
     * Borra un cliente por ID.
     */
    public void borrar(int id) {
        String sql = "DELETE FROM clientes WHERE id = ?";

        Connection conn = ConexionBD.getConexion();
        if (conn == null) {
            System.err.println("No se pudo borrar cliente porque no hay conexión.");
            return;
        }

        try (conn; PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al borrar cliente: " + e.getMessage());
        }
    }

    /**
     * Devuelve una lista con todos los clientes de la tabla.
     */
    public List<Cliente> listarTodos() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM clientes";

        Connection conn = ConexionBD.getConexion();
        if (conn == null) {
            System.err.println("No se pudo listar clientes porque no hay conexión.");
            return clientes; // lista vacía
        }

        try (conn; Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("email"),
                        rs.getString("telefono"),
                        rs.getString("direccion"),
                        rs.getString("fecha_registro")
                );
                clientes.add(cliente);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar clientes: " + e.getMessage());
        }

        return clientes;
    }
}

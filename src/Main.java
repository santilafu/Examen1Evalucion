import vista.VentanaClientes;
import dao.ClienteDAO;

import javax.swing.*;

/**
 * Clase principal del programa.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando el programa...");
        // Ejecutar la interfaz en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            try {
                System.out.println("Insertando clientes de prueba...");
                ClienteDAO clienteDAO = new ClienteDAO();
                clienteDAO.insertarClientesDePrueba();

                System.out.println("Abriendo la ventana principal...");
                VentanaClientes ventana = new VentanaClientes();
                ventana.setVisible(true);
                System.out.println("Ventana principal abierta correctamente.");
            } catch (Exception e) {
                System.err.println("Error al iniciar el programa: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
}

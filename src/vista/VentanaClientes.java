package vista;

import dao.ClienteDAO;
import modelo.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Ventana principal para gestionar los clientes (CRUD con Swing).
 */
public class VentanaClientes extends JFrame {

    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtEmail;
    private JTextField txtTelefono;
    private JTextField txtDireccion;

    private JTable tablaClientes;
    private DefaultTableModel modeloTabla;

    private final ClienteDAO clienteDAO = new ClienteDAO();

    public VentanaClientes() {
        setTitle("CRUD Clientes - Gestión de Base de Datos");
        setSize(800, 600);
        setLocationRelativeTo(null); // centrar
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Crear tabla si no existe
        clienteDAO.crearTablaSiNoExiste();

        System.out.println("Inicializando componentes de la ventana...");
        inicializarComponentes();
        cargarClientes();
    }

    /**
     * Inicializa todos los componentes gráficos y el layout.
     */
    private void inicializarComponentes() {
        setLayout(new BorderLayout());

        // Panel de formulario (arriba)
        JPanel panelFormulario = new JPanel(new GridLayout(2, 5, 5, 5));
        txtNombre = new JTextField();
        txtApellidos = new JTextField();
        txtEmail = new JTextField();
        txtTelefono = new JTextField();
        txtDireccion = new JTextField();

        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del cliente"));

        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(new JLabel("Apellidos:"));
        panelFormulario.add(new JLabel("Email:"));
        panelFormulario.add(new JLabel("Teléfono:"));
        panelFormulario.add(new JLabel("Dirección:"));

        panelFormulario.add(txtNombre);
        panelFormulario.add(txtApellidos);
        panelFormulario.add(txtEmail);
        panelFormulario.add(txtTelefono);
        panelFormulario.add(txtDireccion);

        add(panelFormulario, BorderLayout.NORTH);

        // Tabla (centro)
        modeloTabla = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Apellidos", "Email", "Teléfono", "Dirección", "Fecha registro"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // tabla solo lectura
            }
        };

        tablaClientes = new JTable(modeloTabla);
        tablaClientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Cuando seleccionamos una fila, cargamos los datos en el formulario
        tablaClientes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarClienteSeleccionadoEnFormulario();
            }
        });

        JScrollPane scrollTabla = new JScrollPane(tablaClientes);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("Listado de clientes"));
        add(scrollTabla, BorderLayout.CENTER);

        // Panel de botones (abajo)
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnAgregar = new JButton("Agregar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnRefrescar = new JButton("Refrescar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnRefrescar);

        add(panelBotones, BorderLayout.SOUTH);

        // Listeners de los botones
        btnAgregar.addActionListener(e -> agregarCliente());
        btnActualizar.addActionListener(e -> actualizarCliente());
        btnEliminar.addActionListener(e -> eliminarCliente());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        btnRefrescar.addActionListener(e -> cargarClientes());
    }

    /**
     * Carga todos los clientes desde la BD a la tabla.
     */
    private void cargarClientes() {
        modeloTabla.setRowCount(0); // vaciar tabla

        List<Cliente> clientes = clienteDAO.listarTodos();
        for (Cliente c : clientes) {
            modeloTabla.addRow(new Object[]{
                    c.getId(),
                    c.getNombre(),
                    c.getApellidos(),
                    c.getEmail(),
                    c.getTelefono(),
                    c.getDireccion(),
                    c.getFechaRegistro()
            });
        }
    }

    /**
     * Carga los datos del cliente seleccionado en la tabla al formulario.
     */
    private void cargarClienteSeleccionadoEnFormulario() {
        int fila = tablaClientes.getSelectedRow();
        if (fila == -1) {
            return;
        }

        txtNombre.setText(String.valueOf(modeloTabla.getValueAt(fila, 1)));
        txtApellidos.setText(String.valueOf(modeloTabla.getValueAt(fila, 2)));
        txtEmail.setText(String.valueOf(modeloTabla.getValueAt(fila, 3)));
        txtTelefono.setText(String.valueOf(modeloTabla.getValueAt(fila, 4)));
        txtDireccion.setText(String.valueOf(modeloTabla.getValueAt(fila, 5)));
    }

    /**
     * Limpia el formulario y deselecciona la tabla.
     */
    private void limpiarFormulario() {
        txtNombre.setText("");
        txtApellidos.setText("");
        txtEmail.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");
        tablaClientes.clearSelection();
    }

    /**
     * Crea un Cliente a partir del formulario. Devuelve null si faltan campos obligatorios.
     */
    private Cliente crearClienteDesdeFormulario(boolean requiereId) {
        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String email = txtEmail.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String direccion = txtDireccion.getText().trim();

        if (nombre.isEmpty() || apellidos.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Nombre y apellidos son obligatorios.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }

        Cliente cliente = new Cliente(nombre, apellidos, email, telefono, direccion);

        if (requiereId) {
            int fila = tablaClientes.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this,
                        "Selecciona un cliente en la tabla para actualizar.",
                        "Aviso",
                        JOptionPane.WARNING_MESSAGE);
                return null;
            }
            int id = (int) modeloTabla.getValueAt(fila, 0);
            cliente.setId(id);
        }

        return cliente;
    }

    /**
     * Lógica para agregar un nuevo cliente.
     */
    private void agregarCliente() {
        Cliente cliente = crearClienteDesdeFormulario(false);
        if (cliente == null) {
            return;
        }

        clienteDAO.insertar(cliente);
        cargarClientes();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this,
                "Cliente agregado correctamente.",
                "Información",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Lógica para actualizar un cliente seleccionado.
     */
    private void actualizarCliente() {
        Cliente cliente = crearClienteDesdeFormulario(true);
        if (cliente == null) {
            return;
        }

        clienteDAO.actualizar(cliente);
        cargarClientes();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this,
                "Cliente actualizado correctamente.",
                "Información",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Lógica para eliminar un cliente seleccionado.
     */
    private void eliminarCliente() {
        int fila = tablaClientes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un cliente en la tabla para eliminar.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) modeloTabla.getValueAt(fila, 0);

        int opcion = JOptionPane.showConfirmDialog(this,
                "¿Seguro que quieres eliminar el cliente con ID " + id + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {
            clienteDAO.borrar(id);
            cargarClientes();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this,
                    "Cliente eliminado correctamente.",
                    "Información",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
}

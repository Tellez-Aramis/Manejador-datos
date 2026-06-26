package compraventa;

import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import javax.swing.table.DefaultTableModel;


public class ClientesGUI extends JFrame {
    private final ClientesDAO clientesDAO;
    private final JTextField txtRFC, txtNombre, txtApePaterno, txtApeMaterno, txtCalle, txtNumero, txtColonia, txtCodigoPostal, txtAlcaldia;
    private final JTable table;
    private final JButton btnAgregar, btnActualizar, btnEliminar, btnBuscar, btnLimpiar;
    private final JTextField txtBuscar;
    
    public ClientesGUI() {
        clientesDAO = new ClientesDAO();
        
        // Inicializar componentes
        txtRFC = new JTextField();
        txtNombre = new JTextField();
        txtApePaterno = new JTextField();
        txtApeMaterno = new JTextField();
        txtCalle = new JTextField();
        txtNumero = new JTextField();
        txtColonia = new JTextField();
        txtCodigoPostal = new JTextField();
        txtAlcaldia = new JTextField();
        txtBuscar = new JTextField(20);
        
        table = createTable();
        
        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnBuscar = new JButton("Buscar");
        btnLimpiar = new JButton("Limpiar");
                
        initComponents();
        actualizarTabla();
    }
    
    private void initComponents() {
        setTitle("Gestión de Clientes");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal con BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel de búsqueda en la parte superior
        mainPanel.add(createSearchPanel(), BorderLayout.NORTH);

        // Tabla en el centro
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        // Panel de formulario y botones en el sur
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(createFormPanel(), BorderLayout.NORTH);
        southPanel.add(createButtonPanel(), BorderLayout.SOUTH);

        mainPanel.add(southPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBorder(BorderFactory.createTitledBorder("Buscar RFC"));

        btnBuscar.addActionListener(e -> buscarClientes());

        panel.add(new JLabel("RFC:"));
        panel.add(txtBuscar);
        panel.add(btnBuscar);
        
        return panel;
    }

    private JTable createTable() {
        String[] columnNames = {"RFC", "Nombre", "Apellido Paterno", "Apellido Materno", 
                               "Calle", "Numero de calle", "Colonia", "Código postal", "Alcaldia"};
        
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer que la tabla no sea editable directamente
            }
        };
        
        JTable tabla = new JTable(model);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Listener para cargar datos en el formulario cuando se selecciona una fila
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() != -1) {
                cargarDatosDesdeTabla();
            }
        });

        // Ajustar tamaño de columnas
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setPreferredWidth(120);
        }
        
        return tabla;
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Datos del Cliente"));

        panel.add(new JLabel("RFC:"));
        panel.add(txtRFC);
        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Apellido Paterno:"));
        panel.add(txtApePaterno);
        panel.add(new JLabel("Apellido Materno:"));
        panel.add(txtApeMaterno);
        panel.add(new JLabel("Calle:"));
        panel.add(txtCalle);
        panel.add(new JLabel("Numero de Casa:"));
        panel.add(txtNumero);
        panel.add(new JLabel("Colonia:"));
        panel.add(txtColonia);
        panel.add(new JLabel("Código Postal:"));
        panel.add(txtCodigoPostal);
        panel.add(new JLabel("Alcaldia:"));
        panel.add(txtAlcaldia);
        
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        // Configurar botones
        configurarBoton(btnAgregar, new Color(50, 150, 50), "Agregar", e -> agregarClientes());
        configurarBoton(btnActualizar, new Color(70, 130, 180), "Actualizar", e -> actualizarClientes());
        configurarBoton(btnEliminar, new Color(220, 50, 50), "Eliminar", e -> eliminarClientes());
        configurarBoton(btnLimpiar, new Color(100, 100, 100), "Limpiar", e -> limpiarCampos());

        panel.add(btnAgregar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnLimpiar);
        
        return panel;
    }
    
    private void configurarBoton(JButton boton, Color color, String texto, ActionListener accion) {
        boton.setText(texto);
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.addActionListener(accion);
    }

    private void agregarClientes() {
        try {
            if (!validarCampos()) return;
            
            Clientes cliente = crearClienteDesdeFormulario();
            clientesDAO.agregarClientes(cliente);
            
            JOptionPane.showMessageDialog(this, "Cliente agregado con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            actualizarTabla();
            limpiarCampos();
        } catch (SQLException ex) {
            mostrarError("Error al agregar: " + ex.getMessage());
        } catch (NumberFormatException ex) {
            mostrarError("Número de casa y código postal deben ser valores numéricos");
        }
    }

   private void actualizarClientes() {
        try {
            if (table.getSelectedRow() == -1) {
                mostrarAdvertencia("Por favor seleccione un registro para actualizar");
                return;
            }

            if (!validarCampos()) return;

            Clientes clientes = crearClienteDesdeFormulario();
            clientesDAO.actualizarClientes(clientes);

            JOptionPane.showMessageDialog(this, "Registro actualizado con éxito", 
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            actualizarTabla();
            limpiarCampos();
        } catch (SQLException ex) {
            ex.printStackTrace(); // Añade esto para depuración
            mostrarError("Error al actualizar: " + ex.getMessage());
        } catch (NumberFormatException ex) {
            ex.printStackTrace(); // Añade esto para depuración
            mostrarError("Número de casa y código postal deben ser valores numéricos");
        } catch (Exception ex) {
            ex.printStackTrace(); // Captura cualquier otro error inesperado
            mostrarError("Error inesperado: " + ex.getMessage());
        }
    }

    private void eliminarClientes() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            mostrarAdvertencia("Por favor seleccione un registro para eliminar");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro que desea eliminar este registro?",
            "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                String RFC = table.getValueAt(selectedRow, 0).toString();
                clientesDAO.eliminarClientes(RFC);
                JOptionPane.showMessageDialog(this, "Registro eliminado con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                actualizarTabla();
                limpiarCampos();
            } catch (SQLException ex) {
                mostrarError("Error al eliminar: " + ex.getMessage());
            }
        }
    }

    private void buscarClientes() {
        String criterio = txtBuscar.getText().trim();

        if (criterio.isEmpty()) {
            actualizarTabla();
            return;
        }

        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        try {
            Clientes clientes =clientesDAO.buscarPorRFC(criterio);

            if (clientes==null) {
                JOptionPane.showMessageDialog(this, 
                    "No se encontraron clientes con el RFC: " + criterio,
                    "Búsqueda sin resultados", 
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                    model.addRow(crearFilaCliente(clientes));
                }
            
        } catch (SQLException ex) {
            mostrarError("Error al realizar la búsqueda: " + ex.getMessage());
        }
    }

    private void cargarDatosDesdeTabla() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            txtRFC.setText(table.getValueAt(selectedRow, 0).toString());
            txtNombre.setText(table.getValueAt(selectedRow, 1).toString());
            txtApePaterno.setText(table.getValueAt(selectedRow, 2).toString());
            txtApeMaterno.setText(table.getValueAt(selectedRow, 3).toString());
            txtCalle.setText(table.getValueAt(selectedRow, 4).toString());
            txtNumero.setText(table.getValueAt(selectedRow, 5).toString());
            txtColonia.setText(table.getValueAt(selectedRow, 6).toString());
            txtCodigoPostal.setText(table.getValueAt(selectedRow, 7).toString());
            txtAlcaldia.setText(table.getValueAt(selectedRow, 8).toString());
        }
    }

    private void actualizarTabla() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        
        try {
            List<Clientes> listaClientes = clientesDAO.listarTodo();
            for (Clientes cliente : listaClientes) {
                model.addRow(crearFilaCliente(cliente));
            }
        } catch (SQLException ex) {
            mostrarError("Error al listar: " + ex.getMessage());
        }
    }

    private Object[] crearFilaCliente(Clientes cliente) {
        return new Object[]{
            cliente.getRFC(),
            cliente.getNombre(),
            cliente.getApellidoP(),
            cliente.getApellidoM(),
            cliente.getCalle(),
            cliente.getNumeroCalle(),
            cliente.getColonia(),
            cliente.getCP(),
            cliente.getAlcaldia()
        };
    }

    private Clientes crearClienteDesdeFormulario() {
        Clientes cliente = new Clientes();
        cliente.setRFC(txtRFC.getText());
        cliente.setNombre(txtNombre.getText());
        cliente.setApellidoP(txtApePaterno.getText());
        cliente.setApellidoM(txtApeMaterno.getText());
        cliente.setCalle(txtCalle.getText());
        cliente.setNumeroCalle(Integer.parseInt(txtNumero.getText()));
        cliente.setColonia(txtColonia.getText());
        cliente.setCP(Integer.parseInt(txtCodigoPostal.getText()));
        cliente.setAlcaldia(txtAlcaldia.getText());
        return cliente;
    }

    private boolean validarCampos() {
        if (txtRFC.getText().trim().isEmpty() ||
            txtNombre.getText().trim().isEmpty() ||
            txtApePaterno.getText().trim().isEmpty() ||
            txtCalle.getText().trim().isEmpty() ||
            txtNumero.getText().trim().isEmpty() ||
            txtColonia.getText().trim().isEmpty() ||
            txtCodigoPostal.getText().trim().isEmpty() ||
            txtAlcaldia.getText().trim().isEmpty()) {
            
            mostrarAdvertencia("Todos los campos excepto Apellido Materno son obligatorios");
            return false;
        }
        
        try {
            Integer.parseInt(txtNumero.getText());
            Integer.parseInt(txtCodigoPostal.getText());
        } catch (NumberFormatException e) {
            mostrarAdvertencia("Número de casa y código postal deben ser valores numéricos");
            return false;
        }
        
        return true;
    }

    private void limpiarCampos() {
        txtRFC.setText("");
        txtNombre.setText("");
        txtApePaterno.setText("");
        txtApeMaterno.setText("");
        txtCalle.setText("");
        txtNumero.setText("");
        txtColonia.setText("");
        txtCodigoPostal.setText("");
        txtAlcaldia.setText("");
        table.clearSelection();
    }
    

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void mostrarAdvertencia(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Advertencia", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClientesGUI());
    }
    
}
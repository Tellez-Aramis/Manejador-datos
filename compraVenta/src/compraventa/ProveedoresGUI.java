package compraventa;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import javax.swing.table.DefaultTableModel;
import java.sql.Date; 

public class ProveedoresGUI extends JFrame {
    private final ProveedoresDAO proveedoresDAO;
    private final JTextField txtRFC, txtNomEmpresa, txtNombreRepresentante, txtApeP_Representante, txtTelContacto;
    private final JComboBox<String> txtDiaPedido, txtDiaEntrega, txtTipoPago;
    private final JTable table;
    private final JButton btnAgregar, btnActualizar, btnEliminar, btnBuscar, btnLimpiar;
    private final JTextField txtBuscar;
    
    public ProveedoresGUI() {
        proveedoresDAO = new ProveedoresDAO();
        
        // Inicializar componentes
        txtRFC = new JTextField();
        txtNomEmpresa = new JTextField();
        txtNombreRepresentante = new JTextField();
        txtApeP_Representante = new JTextField();
        txtTelContacto = new JTextField();
        
        // Configurar comboboxes
        txtDiaPedido = new JComboBox<>(new String[]{"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"});
        txtDiaEntrega = new JComboBox<>(new String[]{"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"});
        txtTipoPago = new JComboBox<>(new String[]{"Efectivo", "Transferencia", "Cheque", "Crédito 30 días"});
        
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
        setTitle("Gestión de Proveedores");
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

        btnBuscar.addActionListener(e -> buscarProveedores());

        panel.add(new JLabel("RFC:"));
        panel.add(txtBuscar);
        panel.add(btnBuscar);
        
        return panel;
    }

    private JTable createTable() {
        String[] columnNames = {"RFC", "Empresa", "Representante", "Apellido Rep.", 
                               "Teléfono", "Día Pedido", "Día Entrega", "Tipo Pago"};
        
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable tabla = new JTable(model);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() != -1) {
                cargarDatosDesdeTabla();
            }
        });

        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setPreferredWidth(120);
        }
        
        return tabla;
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Datos del Proveedor"));

        panel.add(new JLabel("RFC:"));
        panel.add(txtRFC);
        panel.add(new JLabel("Nombre Empresa:"));
        panel.add(txtNomEmpresa);
        panel.add(new JLabel("Nombre Representante:"));
        panel.add(txtNombreRepresentante);
        panel.add(new JLabel("Apellido Representante:"));
        panel.add(txtApeP_Representante);
        panel.add(new JLabel("Teléfono Contacto:"));
        panel.add(txtTelContacto);
        panel.add(new JLabel("Día Pedido:"));
        panel.add(txtDiaPedido);
        panel.add(new JLabel("Día Entrega:"));
        panel.add(txtDiaEntrega);
        panel.add(new JLabel("Tipo Pago:"));
        panel.add(txtTipoPago);
        
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        configurarBoton(btnAgregar, new Color(50, 150, 50), "Agregar", e -> agregarProveedor());
        configurarBoton(btnActualizar, new Color(70, 130, 180), "Actualizar", e -> actualizarProveedor());
        configurarBoton(btnEliminar, new Color(220, 50, 50), "Eliminar", e -> eliminarProveedor());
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

    private void agregarProveedor() {
        try {
            if (!validarCampos()) return;
            
            Proveedores proveedor = crearProveedorDesdeFormulario();
            proveedoresDAO.agregarProveedor(proveedor);
            
            JOptionPane.showMessageDialog(this, "Proveedor agregado con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            actualizarTabla();
            limpiarCampos();
        } catch (SQLException ex) {
            mostrarError("Error al agregar: " + ex.getMessage());
        } catch (NumberFormatException ex) {
            mostrarError("Teléfono debe ser un valor numérico");
        }
    }

    private void actualizarProveedor() {
        try {
            if (table.getSelectedRow() == -1) {
                mostrarAdvertencia("Por favor seleccione un registro para actualizar");
                return;
            }

            if (!validarCampos()) return;

            Proveedores proveedor = crearProveedorDesdeFormulario();
            proveedoresDAO.actualizarProveedor(proveedor);

            JOptionPane.showMessageDialog(this, "Registro actualizado con éxito", 
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            actualizarTabla();
            limpiarCampos();
        } catch (SQLException ex) {
            mostrarError("Error al actualizar: " + ex.getMessage());
        } catch (NumberFormatException ex) {
            mostrarError("Teléfono debe ser un valor numérico");
        }
    }

    private void eliminarProveedor() {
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
                proveedoresDAO.eliminarProveedor(RFC);
                JOptionPane.showMessageDialog(this, "Registro eliminado con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                actualizarTabla();
                limpiarCampos();
            } catch (SQLException ex) {
                mostrarError("Error al eliminar: " + ex.getMessage());
            }
        }
    }

    private void buscarProveedores() {
        String criterio = txtBuscar.getText().trim();

        if (criterio.isEmpty()) {
            actualizarTabla();
            return;
        }

        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        try {
            Proveedores proveedor = proveedoresDAO.buscarPorRfc(criterio);

            if (proveedor == null) {
                JOptionPane.showMessageDialog(this, 
                    "No se encontraron proveedores con el RFC: " + criterio,
                    "Búsqueda sin resultados", 
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                model.addRow(crearFilaProveedor(proveedor));
            }
        } catch (SQLException ex) {
            mostrarError("Error al realizar la búsqueda: " + ex.getMessage());
        }
    }

    private void cargarDatosDesdeTabla() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            txtRFC.setText(table.getValueAt(selectedRow, 0).toString());
            txtNomEmpresa.setText(table.getValueAt(selectedRow, 1).toString());
            txtNombreRepresentante.setText(table.getValueAt(selectedRow, 2).toString());
            txtApeP_Representante.setText(table.getValueAt(selectedRow, 3).toString());
            txtTelContacto.setText(table.getValueAt(selectedRow, 4).toString());
            txtDiaPedido.setSelectedItem(table.getValueAt(selectedRow, 5).toString());
            txtDiaEntrega.setSelectedItem(table.getValueAt(selectedRow, 6).toString());
            txtTipoPago.setSelectedItem(table.getValueAt(selectedRow, 7).toString());
        }
    }

    private void actualizarTabla() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        
        try {
            List<Proveedores> listaProveedores = proveedoresDAO.listarTodos();
            for (Proveedores proveedor : listaProveedores) {
                model.addRow(crearFilaProveedor(proveedor));
            }
        } catch (SQLException ex) {
            mostrarError("Error al listar: " + ex.getMessage());
        }
        
    }

    private Object[] crearFilaProveedor(Proveedores proveedor) {
        return new Object[]{
            proveedor.getRfc(),
            proveedor.getNomEmpresa(),
            proveedor.getNombreRepresentante(),
            proveedor.getApeP_Representante(),
            proveedor.getTelContacto(),
            proveedor.getDiaPedido(),
            proveedor.getDiaEntrega(),
            proveedor.getTipoPago()
        };
    }

    private Proveedores crearProveedorDesdeFormulario() {
        Proveedores proveedor = new Proveedores();
        proveedor.setRfc(txtRFC.getText());
        proveedor.setNomEmpresa(txtNomEmpresa.getText());
        proveedor.setNombreRepresentante(txtNombreRepresentante.getText());
        proveedor.setApeP_Representante(txtApeP_Representante.getText());
        proveedor.setTelContacto(Long.parseLong(txtTelContacto.getText()));
        proveedor.setDiaPedido(txtDiaPedido.getSelectedItem().toString());
        proveedor.setDiaEntrega(txtDiaEntrega.getSelectedItem().toString());
        proveedor.setTipoPago(txtTipoPago.getSelectedItem().toString());
        return proveedor;
    }

    private boolean validarCampos() {
        if (txtRFC.getText().trim().isEmpty() ||
            txtNomEmpresa.getText().trim().isEmpty() ||
            txtNombreRepresentante.getText().trim().isEmpty() ||
            txtTelContacto.getText().trim().isEmpty()) {
            
            mostrarAdvertencia("Todos los campos son obligatorios");
            return false;
        }
        
        try {
            Long.parseLong(txtTelContacto.getText());
        } catch (NumberFormatException e) {
            mostrarAdvertencia("Teléfono debe ser un valor numérico");
            return false;
        }
        
        return true;
    }

    private void limpiarCampos() {
        txtRFC.setText("");
        txtNomEmpresa.setText("");
        txtNombreRepresentante.setText("");
        txtApeP_Representante.setText("");
        txtTelContacto.setText("");
        txtDiaPedido.setSelectedIndex(0);
        txtDiaEntrega.setSelectedIndex(0);
        txtTipoPago.setSelectedIndex(0);
        table.clearSelection();
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void mostrarAdvertencia(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Advertencia", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProveedoresGUI());
    }
}
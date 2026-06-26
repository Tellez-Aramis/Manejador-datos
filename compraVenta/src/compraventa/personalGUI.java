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

public class personalGUI extends JFrame {
    private PersonalDAO personalDAO;
    private JTextField txtNumSS, txtNombre, txtApePaterno, txtApeMaterno, txtTelPersonal, txtTelCasa, txtFechaContrato, txtSueldoBase;
    private JComboBox<String> txtFrecuenciaPago;
    private JTable table;
    private JPanel mainPanel, formPanel, buttonPanel, searchPanel;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnBuscar, btnLimpiar;
    private JTextField txtBuscar;

    public personalGUI() {
        personalDAO = new PersonalDAO();
        initComponents();
        actualizarTabla();
    }

    private void initComponents() {
        setTitle("Gestión de Personal");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal con BorderLayout
        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel de búsqueda en la parte superior
        createSearchPanel();
        mainPanel.add(searchPanel, BorderLayout.NORTH);

        // Tabla en el centro
        createTable();
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        // Panel de formulario y botones en el sur
        createFormPanel();
        createButtonPanel();
        
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(formPanel, BorderLayout.NORTH);
        southPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(southPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private void createSearchPanel() {
        searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Buscar Personal"));
        
        txtBuscar = new JTextField(20);
        btnBuscar = new JButton("Buscar");
        
        btnBuscar.addActionListener(e -> buscarPersonal());
        
        searchPanel.add(new JLabel("Número de Seguro Social o Nombre:"));
        searchPanel.add(txtBuscar);
        searchPanel.add(btnBuscar);
    }

    private void createTable() {
        String[] columnNames = {"NumSS", "Nombre", "Apellido Paterno", "Apellido Materno", 
                               "Tel Personal", "Tel Casa", "Fecha Contrato", "Frecuencia Pago", "Sueldo"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer que la tabla no sea editable directamente
            }
        };
        
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Listener para cargar datos en el formulario cuando se selecciona una fila
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                cargarDatosDesdeTabla();
            }
        });
        
        // Ajustar tamaño de columnas
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(120);
        }
    }

    private void createFormPanel() {
        formPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Datos del Personal"));
        
        txtNumSS = new JTextField();
        txtNombre = new JTextField();
        txtApePaterno = new JTextField();
        txtApeMaterno = new JTextField();
        txtTelPersonal = new JTextField();
        txtTelCasa = new JTextField();
        txtFechaContrato = new JTextField();
        txtSueldoBase = new JTextField();
        
        String[] frecuencias = {"Semanal", "Quincenal", "Mensual"};
        txtFrecuenciaPago = new JComboBox<>(frecuencias);
        
        formPanel.add(new JLabel("Número de Seguro Social:"));
        formPanel.add(txtNumSS);
        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(txtNombre);
        formPanel.add(new JLabel("Apellido Paterno:"));
        formPanel.add(txtApePaterno);
        formPanel.add(new JLabel("Apellido Materno:"));
        formPanel.add(txtApeMaterno);
        formPanel.add(new JLabel("Teléfono Personal:"));
        formPanel.add(txtTelPersonal);
        formPanel.add(new JLabel("Teléfono de Casa:"));
        formPanel.add(txtTelCasa);
        formPanel.add(new JLabel("Fecha de Contrato (yyyy-MM-dd):"));
        formPanel.add(txtFechaContrato);
        formPanel.add(new JLabel("Frecuencia de Pago:"));
        formPanel.add(txtFrecuenciaPago);
        formPanel.add(new JLabel("Sueldo:"));
        formPanel.add(txtSueldoBase);
    }

    private void createButtonPanel() {
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        
        // Establecer colores para los botones
        btnAgregar.setBackground(new Color(50, 150, 50));
        btnAgregar.setForeground(Color.WHITE);
        btnActualizar.setBackground(new Color(70, 130, 180));
        btnActualizar.setForeground(Color.WHITE);
        btnEliminar.setBackground(new Color(220, 50, 50));
        btnEliminar.setForeground(Color.WHITE);
        btnLimpiar.setBackground(new Color(100, 100, 100));
        btnLimpiar.setForeground(Color.WHITE);
        
        // Asignar acciones a los botones
        btnAgregar.addActionListener(e -> agregarPersonal());
        btnActualizar.addActionListener(e -> actualizarPersonal());
        btnEliminar.addActionListener(e -> eliminarPersonal());
        btnLimpiar.addActionListener(e -> limpiarCampos());
       
        buttonPanel.add(btnAgregar);
        buttonPanel.add(btnActualizar);
        buttonPanel.add(btnEliminar);
        buttonPanel.add(btnLimpiar);
    }

    private void agregarPersonal() {
        try {
            Personal personal = new Personal();
            personal.setNumSS(Integer.parseInt(txtNumSS.getText()));
            personal.setNombre(txtNombre.getText());
            personal.setApePaterno(txtApePaterno.getText());
            personal.setApeMaterno(txtApeMaterno.getText());
            try {
                // Convertir String a long para teléfonos
                personal.setTelPersonal(Long.parseLong(txtTelPersonal.getText()));
                personal.setTelCasa(Long.parseLong(txtTelCasa.getText()));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Los teléfonos deben contener solo números", "Error", JOptionPane.ERROR_MESSAGE);
                return; // Detener la ejecución si hay error
            }

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            java.util.Date fecha = sdf.parse(txtFechaContrato.getText());
            personal.setFechaContrato(new java.sql.Date(fecha.getTime()));

            personal.setFrecuenciaPago(txtFrecuenciaPago.getSelectedItem().toString());
            personal.setSueldoBase(Double.parseDouble(txtSueldoBase.getText()));

            personalDAO.agregarPersonal(personal);
            JOptionPane.showMessageDialog(this, "Personal agregado con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            actualizarTabla();
            limpiarCampos();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al agregar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "Formato de fecha incorrecto. Use yyyy-MM-dd", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error en formato numérico", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarPersonal() {
        try {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Por favor seleccione un registro para actualizar",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Personal personal = new Personal();
            personal.setNumSS(Integer.parseInt(txtNumSS.getText()));
            personal.setNombre(txtNombre.getText());
            personal.setApePaterno(txtApePaterno.getText());
            personal.setApeMaterno(txtApeMaterno.getText());
            try {
            // Convertir String a long para teléfonos
            personal.setTelPersonal(Long.parseLong(txtTelPersonal.getText()));
            personal.setTelCasa(Long.parseLong(txtTelCasa.getText()));
                } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Los teléfonos deben contener solo números", "Error", JOptionPane.ERROR_MESSAGE);
                return; // Detener la ejecución si hay error
            }      

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            java.util.Date fecha = sdf.parse(txtFechaContrato.getText());
            personal.setFechaContrato(new java.sql.Date(fecha.getTime()));

            personal.setFrecuenciaPago(txtFrecuenciaPago.getSelectedItem().toString());
            personal.setSueldoBase(Double.parseDouble(txtSueldoBase.getText()));
            
            personalDAO.actualizarPersonal(personal);

            JOptionPane.showMessageDialog(this, "Registro actualizado con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            actualizarTabla();
            limpiarCampos();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "Formato de fecha/hora incorrecto",
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Formato numérico incorrecto",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarPersonal() {
        try {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Por favor seleccione un registro para eliminar",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                "¿Está seguro que desea eliminar este registro?",
                "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                int numSS = (int) table.getValueAt(selectedRow, 0);
                personalDAO.eliminarPersonal(numSS);

                JOptionPane.showMessageDialog(this, "Registro eliminado con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                actualizarTabla();
                limpiarCampos();
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

                    private void buscarPersonal() {
               String criterio = txtBuscar.getText().trim();
               if (criterio.isEmpty()) {
                   actualizarTabla();
                   return;
               }

               try {
                   // Convertir String a int con validación
                   int numSS = Integer.parseInt(criterio);

                   DefaultTableModel model = (DefaultTableModel) table.getModel();
                   Personal personal = personalDAO.buscarPorNumSS(numSS);

                   model.setRowCount(0);

                   if (personal == null) {
                       JOptionPane.showMessageDialog(this,
                           "No se encontró personal con el NUMSS: " + numSS,
                           "Búsqueda sin resultados",
                           JOptionPane.INFORMATION_MESSAGE);
                   } else {
                       model.addRow(crearFilaPersonal(personal));
                   }
               } catch (NumberFormatException e) {
                   JOptionPane.showMessageDialog(this,
                       "El NUMSS debe ser un número válido",
                       "Error de formato",
                       JOptionPane.ERROR_MESSAGE);
               } catch (SQLException ex) {
                   mostrarError("Error al realizar la búsqueda: " + ex.getMessage());
               }
           }

    private void cargarDatosDesdeTabla() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            txtNumSS.setText(table.getValueAt(selectedRow, 0).toString());
            txtNombre.setText(table.getValueAt(selectedRow, 1).toString());
            txtApePaterno.setText(table.getValueAt(selectedRow, 2).toString());
            txtApeMaterno.setText(table.getValueAt(selectedRow, 3).toString());
            txtTelPersonal.setText(table.getValueAt(selectedRow, 4).toString());
            txtTelCasa.setText(table.getValueAt(selectedRow, 5).toString());
            txtFechaContrato.setText(table.getValueAt(selectedRow, 6).toString());
            txtFrecuenciaPago.setSelectedItem(table.getValueAt(selectedRow, 7).toString());
            txtSueldoBase.setText(table.getValueAt(selectedRow, 8).toString());
        }
    }

    private void actualizarTabla() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        try {
            List<Personal> listaPersonal = personalDAO.listarTodo();
            for (Personal p : listaPersonal) {
                Object[] row = {
                    p.getNumSS(),
                    p.getNombre(),
                    p.getApePaterno(),
                    p.getApeMaterno(),
                    p.getTelPersonal(),
                    p.getTelCasa(),
                    p.getFechaContrato(),
                    p.getFrecuenciaPago(),
                    p.getSueldoBase()
                };
                model.addRow(row);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al listar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
     private Object[] crearFilaPersonal(Personal personal) {
        return new Object[]{
            personal.getNumSS(),
            personal.getNombre(),
            personal.getApePaterno(),
            personal.getApeMaterno(),
            personal.getTelPersonal(),
            personal.getTelCasa(),
            personal.getFechaContrato(),
            personal.getFrecuenciaPago(),
            personal.getSueldoBase()
        };
    }

    private void limpiarCampos() {
        txtNumSS.setText("");
        txtNombre.setText("");
        txtApePaterno.setText("");
        txtApeMaterno.setText("");
        txtTelPersonal.setText("");
        txtTelCasa.setText("");
        txtFechaContrato.setText("");
        txtFrecuenciaPago.setSelectedIndex(0);
        txtSueldoBase.setText("");
        table.clearSelection();
    }
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new personalGUI());
    }
}
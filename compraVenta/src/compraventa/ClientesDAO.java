package compraventa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientesDAO {  
    // 1. CREATE 
    public void agregarClientes(Clientes clientes) throws SQLException {
        String sql = "INSERT INTO Clientes (RFC, Nombre, ApePaterno, ApeMaterno, Calle, Num, "
                   + "Colonia, CP, Alcaldia) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            setClientesParameters(stmt, clientes);
            stmt.executeUpdate();
        }
    }
     // 2. READ (Obtener un empleado por NumSS)
    public Clientes buscarPorRFC(String RFC) throws SQLException {
        String sql = "SELECT * FROM Clientes WHERE RFC= ?";
        Clientes clientes = null;
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, RFC);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    clientes = mapResultSetToClientes(rs);
                }
            }
        }
        return clientes;
    }

    // 3. READ (Listar todo el personal)
    public List<Clientes> listarTodo() throws SQLException {
        String sql = "SELECT * FROM Clientes";
        List<Clientes> lista = new ArrayList<>();
        
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                lista.add(mapResultSetToClientes(rs));
            }
        }
        return lista;
    }

    // 4. UPDATE (Actualizar un empleado)
    public void actualizarClientes(Clientes clientes) throws SQLException {
        String sql = "UPDATE Clientes SET Nombre=?, ApePaterno=?, ApeMaterno=?, "
                   + "Calle=?, Num=?, Colonia=?, CP=?, "
                   + "Alcaldia=? WHERE RFC=?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Parámetros 1-8: Campos a actualizar
            stmt.setString(1, clientes.getNombre());
            stmt.setString(2, clientes.getApellidoP());
            stmt.setString(3, clientes.getApellidoM());
            stmt.setString(4, clientes.getCalle());
            stmt.setInt(5, clientes.getNumeroCalle());
            stmt.setString(6, clientes.getColonia());
            stmt.setInt(7, clientes.getCP());
            stmt.setString(8, clientes.getAlcaldia());
            
            // Parámetro 9: RFC para el WHERE
            stmt.setString(9, clientes.getRFC());
            
            stmt.executeUpdate();
        }
    }

    // 5. DELETE (Eliminar un empleado)
    public void eliminarClientes(String RFC) throws SQLException {
        String sql = "DELETE FROM Clientes WHERE RFC = ?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, RFC);
            stmt.executeUpdate();
        }
    }

    // --- Métodos auxiliares privados para reutilización ---
    
    private void setClientesParameters(PreparedStatement stmt, Clientes clientes) 
        throws SQLException {
        stmt.setString(1, clientes.getRFC());
        stmt.setString(2, clientes.getNombre());
        stmt.setString(3, clientes.getApellidoP());
        stmt.setString(4, clientes.getApellidoM());
        stmt.setString(5, clientes.getCalle());
        stmt.setInt(6, clientes.getNumeroCalle());
        stmt.setString(7, clientes.getColonia());
        stmt.setInt(8, clientes.getCP());
        stmt.setString(9, clientes.getAlcaldia());
    }

    private Clientes mapResultSetToClientes(ResultSet rs) throws SQLException {
        Clientes clientes = new Clientes();
        clientes.setRFC(rs.getString("RFC"));
        clientes.setNombre(rs.getString("Nombre"));
        clientes.setApellidoP(rs.getString("ApePaterno"));
        clientes.setApellidoP(rs.getString("ApeMaterno"));
        clientes.setCalle(rs.getString("Calle"));
        clientes.setNumeroCalle(rs.getInt("Num"));
        clientes.setColonia(rs.getString("Colonia"));
        clientes.setCP(rs.getInt("CP"));
        clientes.setAlcaldia(rs.getString("Alcaldia"));
        return clientes;
    }
}
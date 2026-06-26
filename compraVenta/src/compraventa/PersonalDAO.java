package compraventa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonalDAO {  
    // 1. CREATE 
    public void agregarPersonal(Personal personal) throws SQLException {
        String sql = "INSERT INTO Personal (NumSS, Nombre, ApePaterno, ApeMaterno, TelPersonal, TelCasa, "
                   + "FechaContrato, FrecuenciaPago, SueldoBase) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            setPersonalParameters(stmt, personal);
            stmt.executeUpdate();
        }
    }

    // 2. READ (Obtener un empleado por NumSS)
    public Personal buscarPorNumSS(int numSS) throws SQLException {
        String sql = "SELECT * FROM Personal WHERE NumSS = ?";
        Personal personal = null;
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, numSS);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    personal = mapResultSetToPersonal(rs);
                }
            }
        }
        return personal;
    }

    // 3. READ (Listar todo el personal)
    public List<Personal> listarTodo() throws SQLException {
        String sql = "SELECT * FROM Personal";
        List<Personal> lista = new ArrayList<>();
        
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                lista.add(mapResultSetToPersonal(rs));
            }
        }
        return lista;
    }

    // 4. UPDATE (Actualizar un empleado)
    public void actualizarPersonal(Personal personal) throws SQLException {
        String sql = "UPDATE Personal SET Nombre=?, ApePaterno=?, ApeMaterno=?, "
                   + "TelPersonal=?, TelCasa=?, FechaContrato=?, FrecuenciaPago=?, "
                   + "SueldoBase=? WHERE NumSS=?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Parámetros 1-8: Campos a actualizar
            stmt.setString(1, personal.getNombre());
            stmt.setString(2, personal.getApePaterno());
            stmt.setString(3, personal.getApeMaterno());
            stmt.setLong(4, personal.getTelPersonal());
            stmt.setLong(5, personal.getTelCasa());
            stmt.setDate(6, new java.sql.Date(personal.getFechaContrato().getTime()));
            stmt.setString(7, personal.getFrecuenciaPago());
            stmt.setDouble(8, personal.getSueldoBase());
            
            // Parámetro 9: NumSS para el WHERE
            stmt.setInt(9, personal.getNumSS());
            
            stmt.executeUpdate();
        }
    }

    // 5. DELETE (Eliminar un empleado)
    public void eliminarPersonal(int numSS) throws SQLException {
        String sql = "DELETE FROM Personal WHERE NumSS = ?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, numSS);
            stmt.executeUpdate();
        }
    }

    // --- Métodos auxiliares privados para reutilización ---
    
    private void setPersonalParameters(PreparedStatement stmt, Personal personal) 
        throws SQLException {
        stmt.setInt(1, personal.getNumSS());
        stmt.setString(2, personal.getNombre());
        stmt.setString(3, personal.getApePaterno());
        stmt.setString(4, personal.getApeMaterno());
        stmt.setLong(5, personal.getTelPersonal());
        stmt.setLong(6, personal.getTelCasa());
        stmt.setDate(7, new java.sql.Date(personal.getFechaContrato().getTime()));
        stmt.setString(8, personal.getFrecuenciaPago());
        stmt.setDouble(9, personal.getSueldoBase());    
    }

    private Personal mapResultSetToPersonal(ResultSet rs) throws SQLException {
        Personal personal = new Personal();
        personal.setNumSS(rs.getInt("NumSS"));
        personal.setNombre(rs.getString("Nombre"));
        personal.setApePaterno(rs.getString("ApePaterno"));
        personal.setApeMaterno(rs.getString("ApeMaterno"));
        personal.setTelPersonal(rs.getLong("TelPersonal"));
        personal.setTelCasa(rs.getLong("TelCasa"));
        personal.setFechaContrato(rs.getDate("FechaContrato"));
        personal.setFrecuenciaPago(rs.getString("FrecuenciaPago"));
        personal.setSueldoBase(rs.getDouble("SueldoBase"));
        return personal;
    }
}
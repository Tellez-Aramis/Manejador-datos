package compraventa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class ProveedoresDAO { 
    // CREATE - Agregar un nuevo proveedor
    public void agregarProveedor(Proveedores proveedor) throws SQLException {
        String sql = "INSERT INTO Proveedores (RFC, NomEmpresa, NombreRepresentante, "
                   + "ApeP_Representante, TelContacto, DiaPedido, DiaEntrega, TipoPago) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
             setProveedoresParameters(stmt, proveedor);
             stmt.executeUpdate();
        }
    }

    //2. READ - Obtener proveedor por RFC
    public Proveedores buscarPorRfc(String rfc) throws SQLException {
        String sql = "SELECT * FROM Proveedores WHERE RFC = ?";
        Proveedores proveedor = null;
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, rfc);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    proveedor = mapResultSetToProveedores(rs);
                }
            }
        }
        return proveedor;
    }

    // READ - Listar todos los proveedores
    public List<Proveedores> listarTodos() throws SQLException {
        String sql = "SELECT * FROM Proveedores";
        List<Proveedores> lista = new ArrayList<>();
        
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                lista.add(mapResultSetToProveedores(rs));
            }
        }
        return lista;
    }

    // UPDATE - Actualizar proveedor
    public void actualizarProveedor(Proveedores proveedor) throws SQLException {
        String sql = "UPDATE Proveedores SET NomEmpresa=?, NombreRepresentante=?, "
                   + "ApeP_Representante=?, TelContacto=?, DiaPedido=?, "
                   + "DiaEntrega=?, TipoPago=? WHERE RFC=?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, proveedor.getNomEmpresa());
            stmt.setString(2, proveedor.getNombreRepresentante());
            stmt.setString(3, proveedor.getApeP_Representante());
            stmt.setLong  (4, proveedor.getTelContacto());
            stmt.setString(5, proveedor.getDiaPedido());
            stmt.setString(6, proveedor.getDiaEntrega());
            stmt.setString(7, proveedor.getTipoPago());
            stmt.setString(8, proveedor.getRfc());
            
            stmt.executeUpdate();
        }
    }

    // DELETE - Eliminar proveedor
    public void eliminarProveedor(String rfc) throws SQLException {
        String sql = "DELETE FROM Proveedores WHERE RFC = ?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, rfc);
            stmt.executeUpdate();
        }
    }

    // Método auxiliar para mapear ResultSet a objeto Proveedor
    private void setProveedoresParameters(PreparedStatement stmt, Proveedores proveedor) 
            throws SQLException {
            stmt.setString(1,proveedor.getRfc());
            stmt.setString(2,proveedor.getNomEmpresa());
            stmt.setString(3,proveedor.getNombreRepresentante());
            stmt.setString(4,proveedor.getApeP_Representante());
            stmt.setLong(5,proveedor.getTelContacto());
            stmt.setString(6,proveedor.getDiaPedido());
            stmt.setString(7,proveedor.getDiaEntrega());
            stmt.setString(8,proveedor.getTipoPago());
    }
    
        private Proveedores mapResultSetToProveedores(ResultSet rs) throws SQLException {
          Proveedores proveedor = new Proveedores();
          proveedor.setRfc(rs.getString("RFC"));
          proveedor.setNomEmpresa(rs.getString("NomEmpresa"));
          proveedor.setNombreRepresentante(rs.getString("NombreRepresentante"));
          proveedor.setApeP_Representante(rs.getString("ApeP_Representante"));
          proveedor.setTelContacto(rs.getLong("TelContacto"));
          proveedor.setDiaPedido(rs.getString("DiaPedido"));
          proveedor.setDiaEntrega(rs.getString("DiaEntrega"));
          proveedor.setTipoPago(rs.getString("TipoPago"));
          return proveedor;
      }

}
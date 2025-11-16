package conexionBD;

import gestionTaller.Repuesto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RepuestoDAO {
    private Connection conn;

    public RepuestoDAO(Connection conn) {
        this.conn = conn;
    }

    // Insertar repuesto en la base de datos
    public void insertarRepuesto(Repuesto repuesto) {
        String sql = "INSERT INTO repuesto (codigo, nombre, stock_actual, stock_minimo) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, repuesto.getCodigo());
            ps.setString(2, repuesto.getNombre());
            ps.setInt(3, repuesto.getStockActual());
            ps.setInt(4, repuesto.getStockMinimo());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("⚠️ Error al insertar repuesto: " + e.getMessage());
        }
    }

    // Listar todos los repuestos
    public List<Repuesto> listarRepuestos() {
        List<Repuesto> lista = new ArrayList<>();
        String sql = "SELECT * FROM repuesto";

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n=== LISTADO DE REPUESTOS ===");
            while (rs.next()) {
                Repuesto r = new Repuesto(
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getInt("stock_actual"),
                        rs.getInt("stock_minimo")
                );
                lista.add(r);
                r.mostrarRepuesto();
            }

        } catch (SQLException e) {
            System.out.println("⚠️ Error al listar repuestos: " + e.getMessage());
        }

        return lista;
    }

    // Buscar repuesto por código
    public Repuesto buscarPorCodigo(String codigo) {
        String sql = "SELECT * FROM repuesto WHERE codigo = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Repuesto(
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getInt("stock_actual"),
                            rs.getInt("stock_minimo")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("⚠️ Error al buscar repuesto: " + e.getMessage());
        }
        return null;
    }
}

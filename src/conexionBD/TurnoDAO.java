package conexionBD;
import java.sql.*;
import gestionTaller.Turno;
import gestionTaller.Cliente;
import gestionTaller.Vehiculo;
import gestionTaller.TipoServicio;

public class TurnoDAO {
    private Connection conn;

    public TurnoDAO() {
        conn = ConexionBD.conectar();
    }

    // Insertar un turno
    public void insertarTurno(Turno turno) {
        String sql = "INSERT INTO turno (cliente_id, vehiculo_id, servicio_id, fecha, hora, estado) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, turno.getCliente().getId());
            ps.setInt(2, turno.getVehiculo().getId());
            ps.setInt(3, turno.getServicio().getId());
            ps.setDate(4, java.sql.Date.valueOf(turno.getFecha()));
            ps.setString(5, "09:00:00");
            ps.setString(6, turno.getEstado());
            ps.executeUpdate();
            System.out.println("✅ Turno registrado correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al insertar turno: " + e.getMessage());
        }
    }

    // Listar turnos
    public void listarTurnos() {
        String sql = "SELECT turno_id, cliente_id, servicio_id, fecha, estado FROM turno";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- LISTADO DE TURNOS ---");
            while (rs.next()) {
                System.out.println("Turno ID: " + rs.getInt("turno_id") +
                                   " | Cliente ID: " + rs.getInt("cliente_id") +
                                   " | Servicio ID: " + rs.getInt("servicio_id") +
                                   " | Fecha: " + rs.getDate("fecha") +
                                   " | Estado: " + rs.getString("estado"));
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al listar turnos: " + e.getMessage());
        }
    }
}

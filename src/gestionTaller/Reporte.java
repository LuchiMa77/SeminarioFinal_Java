package gestionTaller;
import java.util.List;

public class Reporte {
    public static void generarReporte(List<Turno> turnos) {
        System.out.println("\n--- Reporte de Turnos ---");
        for (Turno t : turnos) {
            t.mostrarTurno();
        }
    }
}
package gestionTaller;
import java.time.LocalDate;

public class MovimientoRepuesto {
    private LocalDate fecha;
    private Repuesto repuesto;
    private int cantidad;
    private String tipo;

    public MovimientoRepuesto(LocalDate fecha, Repuesto repuesto, int cantidad, String tipo) {
        this.fecha = fecha;
        this.repuesto = repuesto;
        this.cantidad = cantidad;
        this.tipo = tipo;
    }
}
package gestionTaller;
import java.time.LocalDate;

public class Turno {
    private int id;
    private Cliente cliente;
    private Vehiculo vehiculo;
    private TipoServicio servicio;
    private LocalDate fecha;
    private String estado;
    private Mecanico mecanicoAsignado;

    public Turno(int id, Cliente cliente, Vehiculo vehiculo, TipoServicio servicio, LocalDate fecha) {
        this.id = id;
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.servicio = servicio;
        this.fecha = fecha;
        this.estado = "Pendiente";
    }

    public void asignarMecanico(Mecanico m) {
        this.mecanicoAsignado = m;
        this.estado = "Asignado";
    }
    
    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public TipoServicio getServicio() { return servicio; }
    public LocalDate getFecha() { return fecha; }
    public String getEstado() { return estado; }

    public void mostrarTurno() {
        System.out.println("Turno #" + id + " - Cliente: " + cliente.getNombre() +
                " - Servicio: " + servicio.getNombre() +
                " - Estado: " + estado +
                (mecanicoAsignado != null ? " - Mecanico: " + mecanicoAsignado.getNombre() : ""));
    }
}
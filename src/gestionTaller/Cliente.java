package gestionTaller;
import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private int id;
    private String nombre;
    private String telefono;
    private List<Vehiculo> vehiculos = new ArrayList<>();

    public Cliente(int id, String nombre, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public void agregarVehiculo(Vehiculo v) {
        vehiculos.add(v);
    }

    public int getId(){return id;}
    public String getNombre() { return nombre; }
    public String getTelefono () {return telefono;}
    public List<Vehiculo> getVehiculos() { return vehiculos; }
}
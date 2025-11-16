package gestionTaller;

public class Mecanico extends Usuario {
    private String especialidad;

    public Mecanico(int id, String nombre, String contrasenia, String especialidad) {
        super(id, nombre, contrasenia, "Mecanico");
        this.especialidad = especialidad;
    }

    public void mostrarInfo() {
        System.out.println("Mecánico: " + nombre + " - Especialidad: " + especialidad);
    }
}
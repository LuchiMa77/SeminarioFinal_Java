package gestionTaller;

abstract class Usuario {
    protected int id;
    protected String nombre;
    protected String contrasenia;
    protected String rol;

    public Usuario(int id, String nombre, String contrasenia, String rol) {
        this.id = id;
        this.nombre = nombre;
        this.contrasenia = contrasenia;
        this.rol = rol;
    }

    public String getNombre() { return nombre; }
    public String getRol() { return rol; }
    public abstract void mostrarInfo();
}
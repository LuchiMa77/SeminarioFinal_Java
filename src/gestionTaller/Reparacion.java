package gestionTaller;

public class Reparacion {
    private Turno turno;
    private String descripcion;
    private double costo;
    private boolean finalizada;

    public Reparacion(Turno turno, String descripcion, double costo) {
        this.turno = turno;
        this.descripcion = descripcion;
        this.costo = costo;
        this.finalizada = false;
    }

    public void finalizar() {
        this.finalizada = true;
    }
}
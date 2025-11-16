package gestionTaller;

public class Vehiculo {
    private int id;
    private String patente;
    private String modelo;
    private int anio;

    public Vehiculo(int id, String patente, String modelo, int anio) {
        this.id = id;
        this.patente = patente;
        this.modelo = modelo;
        this.anio = anio;
    }
    public Vehiculo(String patente, String modelo, int anio){
        this(0, patente, modelo, anio);
    }

    public int getId(){return id;}
    public String getPatente() { return patente; }
    public String getModelo() { return modelo; }
}
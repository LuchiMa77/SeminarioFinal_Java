package gestionTaller;

public class Repuesto {
    private String codigo;
    private String nombre;
    private int stockActual;
    private int stockMinimo;

    public Repuesto(String codigo, String nombre, int stockActual, int stockMinimo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
    }
    public String getCodigo(){return codigo;}
    public String getNombre(){return nombre;}
    public int getStockActual(){return stockActual;}
    public int getStockMinimo(){return stockMinimo;}

    public void descontarStock(int cantidad) {
        if (stockActual >= cantidad) stockActual -= cantidad;
    }

    public void mostrarRepuesto() {
        System.out.println("Repuesto: " + nombre + " - Stock actual: " + stockActual);
    }
}
package ar.edu.uade.jjoo.model;

public class Pais {
    private String nombre;
    private String codigoCOI;
    private String continente;
    private Delegacion delegacion;
    public Pais(String nombre, String codigoCOI, String continente) {
        this.nombre = nombre;
        this.codigoCOI = codigoCOI;
        this.continente = continente;
    }
    public String getNombre() {
        return nombre;
    }
    public String getCodigoCOI() {
        return codigoCOI;
    }
    public String getContinente() {
        return continente;
    }
    public Delegacion getDelegacion() {
        return delegacion;
    }
    public void agregarDelegacion(Delegacion delegacion) {
        this.delegacion = delegacion;
    }
    public int getCantidadAtletas() {
        return delegacion != null ? delegacion.getAtletas().size() : 0;
    }
    public Medallero getMedallero() {
        if (delegacion != null) {
            return new Medallero(this);
        }
        return null;
    }
    public int getCantidadEntrenadores() {
        return delegacion != null ? delegacion.getEntrenadores().size() : 0;
    }
}

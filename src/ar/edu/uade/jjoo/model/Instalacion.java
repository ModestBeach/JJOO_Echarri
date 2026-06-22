package ar.edu.uade.jjoo.model;

public class Instalacion {
    private String nombre;
    private String ubicacion;
    private int capacidad;
    private TipoInstalacion tipo;
    private boolean disponible;
    public Instalacion(String nombre, String ubicacion, int capacidad, TipoInstalacion tipo) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.disponible = true;
    }
    public String getNombre() {
        return nombre;
    }
    public String getUbicacion() {
        return ubicacion;
    }
    public int getCapacidad() {
        return capacidad;
    }
    public TipoInstalacion getTipo() {
        return tipo;
    }
    public boolean estaDisponible() {
        return disponible;
    }
    public void reservarInstalacion() {
        if (disponible) {
            disponible = false;
        }
    }
    public void liberarInstalacion() {
        disponible = true;
    }
    public void actualizarCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
}

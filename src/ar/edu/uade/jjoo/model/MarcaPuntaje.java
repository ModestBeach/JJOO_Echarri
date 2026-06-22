package ar.edu.uade.jjoo.model;
public class MarcaPuntaje extends Marca {
    private double puntos;
    public MarcaPuntaje(double puntos) {
        this.puntos = puntos;
    }
    public double getPuntos() {
        return puntos;
    }
    @Override
    public boolean esMejorQue(Marca otraMarca) {
        if (otraMarca instanceof MarcaPuntaje) {
            return this.puntos > ((MarcaPuntaje) otraMarca).getPuntos();
        }
        return false;
    }
    @Override
    public String valorFormateado() {
        return puntos + " puntos";
    }
}

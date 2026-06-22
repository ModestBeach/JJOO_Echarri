package ar.edu.uade.jjoo.model;
public class MarcaTiempo extends Marca {
    private int horas;
    private int minutos;
    private int segundos;
    private int milisegundos;
    public MarcaTiempo(int horas, int minutos, int segundos, int milisegundos) {
        this.horas = horas;
        this.minutos = minutos;
        this.segundos = segundos;
        this.milisegundos = milisegundos;
    }
    public long milisegundos() {
        return (horas * 3600000L) + (minutos * 60000L) + (segundos * 1000L) + milisegundos;
    }
    @Override
    public boolean esMejorQue(Marca otraMarca) {
        if (otraMarca instanceof MarcaTiempo) {
            return this.milisegundos() < ((MarcaTiempo) otraMarca).milisegundos();
        }
        return false;
    }
    @Override
    public String valorFormateado() {
        return String.format("%02d:%02d:%02d.%03d", horas, minutos, segundos, milisegundos);
    }
}

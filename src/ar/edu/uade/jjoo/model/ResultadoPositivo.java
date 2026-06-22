package ar.edu.uade.jjoo.model;
import java.time.LocalDate;
public class ResultadoPositivo extends ResultadoAntidoping {
    private String sustanciaDetectada;
    private double cantidadDetectada;
    public ResultadoPositivo(LocalDate fechaResultado, String observaciones, String sustanciaDetectada, double cantidadDetectada) {
        super(fechaResultado, observaciones);
        this.sustanciaDetectada = sustanciaDetectada;
        this.cantidadDetectada = cantidadDetectada;
    }
    public String getSustanciaDetectada() {
        return sustanciaDetectada;
    }
    public double getCantidadDetectada() {
        return cantidadDetectada;
    }
    @Override
    public boolean validarResultado() {
        return sustanciaDetectada != null && !sustanciaDetectada.isEmpty() && cantidadDetectada > 0;
    }
    @Override
    public boolean requiereSancion() {
        return true; 
    }
    public void quitarMedalla(Atleta atleta) {
        if (atleta != null) {
            atleta.quitarMedalla();
        }
    }
    public void descalificarAtleta(Atleta atleta) {
        if (atleta != null) {
            atleta.descalificar();
        }
    }
}
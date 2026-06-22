package ar.edu.uade.jjoo.model;
import java.time.LocalDate;
public abstract class ResultadoAntidoping {
    protected LocalDate fechaResultado;
    protected String observaciones;
    public ResultadoAntidoping(LocalDate fechaResultado, String observaciones) {
        this.fechaResultado = fechaResultado;
        this.observaciones = observaciones;
    }
    public LocalDate getFechaResultado() {
        return fechaResultado;
    }
    public String getObservaciones() {
        return observaciones;
    }
    public abstract boolean validarResultado();
    public abstract boolean requiereSancion();
}
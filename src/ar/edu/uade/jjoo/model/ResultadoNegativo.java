package ar.edu.uade.jjoo.model;
import java.time.LocalDate;
public class ResultadoNegativo extends ResultadoAntidoping {
    public ResultadoNegativo(LocalDate fechaResultado, String observaciones) {
        super(fechaResultado, observaciones);
    }
    @Override
    public boolean validarResultado() {
        return true;
    }
    @Override
    public boolean requiereSancion() {
        return false;
    }
    public void quitarMedalla(Medalla medalla) {
    }
    public void descalificarAtleta(Atleta atleta) {
    }
}
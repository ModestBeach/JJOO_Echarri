package ar.edu.uade.jjoo.model;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
public class Laboratorio {
    private String nombre;
    private Pais pais;
    private boolean habilitadoPorWada;
    private List<Muestra> muestras;
    public Laboratorio(String nombre, Pais pais, boolean habilitadoPorWada) {
        this.nombre = nombre;
        this.pais = pais;
        this.habilitadoPorWada = habilitadoPorWada;
        this.muestras = new ArrayList<>();
    }
    public String getNombre() {
        return nombre;
    }
    public Pais getPais() {
        return pais;
    }
    public boolean isHabilitadoPorWada() {
        return habilitadoPorWada;
    }
    public List<Muestra> getMuestras() {
        return muestras;
    }
    public ResultadoAntidoping analizarMuestra(Muestra muestra) {
        if (!habilitadoPorWada || muestra == null || !muestra.validarIntegridad()) {
            muestra.setEstado(EstadoMuestra.INVALIDA);
            return null;
        }
        muestra.setEstado(EstadoMuestra.ANALIZADA);
        return new ResultadoNegativo(LocalDate.now(), "Muestra sin sustancias");
    }
    public ResultadoAntidoping emitirResultado(ControlAntidoping controlAntidoping) {
        if (controlAntidoping != null && controlAntidoping.getMuestra() != null) {
            ResultadoAntidoping resultado = analizarMuestra(controlAntidoping.getMuestra());
            controlAntidoping.registrarResultado(resultado);
            return resultado;
        }
        return null;
    }
    public void registrarMuestra(Muestra muestra) {
        if (muestra != null && !muestras.contains(muestra)) {
            muestras.add(muestra);
        }
    }
}
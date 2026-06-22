package ar.edu.uade.jjoo.model;

import java.time.LocalDate;

public class ControlAntidoping {
    private int id;
    private LocalDate fecha;
    private TipoControl tipo;
    private Atleta atleta;
    private Laboratorio laboratorio;
    private Muestra muestra;
    private ResultadoAntidoping resultado; 
    public ControlAntidoping(int id, LocalDate fecha, TipoControl tipo, Atleta atleta, Laboratorio laboratorio, Muestra muestra) {
        this.id = id;
        this.fecha = fecha;
        this.tipo = tipo;
        this.atleta = atleta;
        this.laboratorio = laboratorio;
        this.muestra = muestra;
        this.resultado = null; 
    }
    public int getId() {
        return id;
    }
    public LocalDate getFecha() {
        return fecha;
    }
    public TipoControl getTipo() {
        return tipo;
    }
    public Atleta getAtleta() {
        return atleta;
    }
    public Laboratorio getLaboratorio() {
        return laboratorio;
    }
    public Muestra getMuestra() {
        return muestra;
    }
    public ResultadoAntidoping getResultado() {
        return resultado;
    }
    public void iniciarControl() {
        if (muestra != null) {
            muestra.sellarMuestra();
        }
    }
    public void enviarMuestra() {
        if (muestra != null && laboratorio != null) {
            muestra.enviarLaboratorio(laboratorio);
        }
    }
    public void registrarResultado(ResultadoAntidoping resultadoAntidoping) {
        this.resultado = resultadoAntidoping;
        if (resultadoAntidoping != null && resultadoAntidoping.requiereSancion()) {
            descalificarAtleta(this.atleta);
        }
    }
    public boolean validarControl() {
        return atleta != null && muestra != null && muestra.validarIntegridad();
    }
    public void descalificarAtleta(Atleta atleta) {
        if (atleta != null) {
            atleta.agregarControlAntidoping(this); 
        }
    }
    public boolean esPositivo() {
        return this.resultado != null && this.resultado.requiereSancion();
    }
}
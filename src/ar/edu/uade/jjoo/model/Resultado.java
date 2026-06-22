package ar.edu.uade.jjoo.model;
import java.time.LocalDateTime;
public class Resultado {
    private Atleta atleta;
    private Competencia competencia;
    private Marca marca;
    private int posicion;
    private LocalDateTime fechaRegistro;
    private boolean validado;
    private Medalla medalla;
    public Resultado(Atleta atleta, Competencia competencia, Marca marca, int posicion, LocalDateTime fechaRegistro) {
        this.atleta = atleta;
        this.competencia = competencia;
        this.marca = marca;
        this.posicion = posicion;
        this.fechaRegistro = fechaRegistro;
        this.validado = false;
        this.medalla = null;
    }
    public Atleta getAtleta() {
        return atleta;
    }
    public Competencia getCompetencia() {
        return competencia;
    }
    public Marca getMarca() {
        return marca;
    }
    public int getPosicion() {
        return posicion;
    }
    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }
    public boolean isValidado() {
        return validado;
    }
    public int calcularPosicion(){
        return posicion;
    }
    public Medalla getMedalla() {
        return medalla;
    }
    public void setMedalla(Medalla medalla) {
        this.medalla = medalla;
    }
    public boolean validarResultado() {
        if (competencia.getEstado() == EstadoCompetencia.TERMINADA) {
            this.validado = true;
            return true;
        }
        return false;
    }
    public boolean esNuevoRecord(Record recordActual) {
        return marca.esMejorQue(recordActual.getMarca());
    }
    public void actualizarMarca(Disciplina disciplina) {
        Record recordActual = disciplina.getRecordActual();
        if (recordActual == null || esNuevoRecord(recordActual)) {
            Record nuevoRecord = new Record(disciplina, atleta, marca, fechaRegistro);
            disciplina.actualizarRecord(nuevoRecord);
        }
    }
}

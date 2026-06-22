package ar.edu.uade.jjoo.model;
import java.time.LocalDateTime;
public class Record {
    private Disciplina disciplina;
    private Atleta atleta;
    private Marca marca;
    private LocalDateTime fecha;
    public Record(Disciplina disciplina, Atleta atleta, Marca marca, LocalDateTime fecha) {
        this.disciplina = disciplina;
        this.atleta = atleta;
        this.marca = marca;
        this.fecha = fecha;
    }
    public Disciplina getDisciplina() {
        return disciplina;
    }
    public Atleta getAtleta() {
        return atleta;
    }
    public Marca getMarca() {
        return marca;
    }
    public LocalDateTime getFecha() {
        return fecha;
    }
    public void actualizarRecord(Marca nuevaMarca, LocalDateTime nuevaFecha) {
        if (nuevaMarca.esMejorQue(marca)) {
            this.marca = nuevaMarca;
            this.fecha = nuevaFecha;
        }
    }
    public boolean esMejorQue(Record otroRecord) {
        if (otroRecord == null || otroRecord.getMarca() == null) {
            return true;
        }
        return this.marca.esMejorQue(otroRecord.getMarca());
    }
}

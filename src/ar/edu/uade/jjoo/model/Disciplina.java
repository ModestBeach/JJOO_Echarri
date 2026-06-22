package ar.edu.uade.jjoo.model;
import java.util.ArrayList;
import java.util.List;
public class Disciplina {
    private String nombre;
    private Marca tipoMarca;
    private Deporte deporte;
    private List<Competencia> competencias;
    private Record recordActual;
    public Disciplina(String nombre, Marca tipoMarca, Deporte deporte) {
        this.nombre = nombre;
        this.tipoMarca = tipoMarca;
        this.deporte = deporte;
        this.competencias = new ArrayList<>();
        this.recordActual = null;
    }
    public String getNombre() {
        return nombre;
    }
    public Marca getTipoMarca() {
        return tipoMarca;
    }
    public Deporte getDeporte() {
        return deporte;
    }
    public List<Competencia> getCompetencias() {
        return competencias;
    }
    public Record getRecordActual() {
        return recordActual;
    }
    public void agregarCompetencia(Competencia competencia) {
        competencias.add(competencia);
    }
    public void actualizarRecord(Record nuevoRecord) {
        if (recordActual == null || nuevoRecord.esMejorQue(recordActual)) {
            recordActual = nuevoRecord;
        }
    }
    public Record getRecord() {
        return recordActual;
    }
    public List<Competencia> listarCompetencias() {
        return new ArrayList<>(competencias);
    }
}

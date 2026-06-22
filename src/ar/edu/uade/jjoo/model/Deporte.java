package ar.edu.uade.jjoo.model;
import java.util.ArrayList;
import java.util.List;
public class Deporte {
    private String nombre;
    private List<Disciplina> disciplinas;
    public Deporte(String nombre) {
        this.nombre = nombre;
        this.disciplinas = new ArrayList<>();
    }
    public String getNombre() {
        return nombre;
    }
    public List<Disciplina> getDisciplinas() {
        return disciplinas;
    }
    public void agregarDisciplina(Disciplina disciplina) {
        disciplinas.add(disciplina);
    }
    public void eliminarDisciplina(Disciplina disciplina) {
        disciplinas.remove(disciplina);
    }
    public List<Competencia> listarCompetencias() {
        List<Competencia> competencias = new ArrayList<>();
        for (Disciplina disciplina : disciplinas) {
            competencias.addAll(disciplina.getCompetencias());
        }
        return competencias;
    }
    public int getCantidadDisciplinas() {
        return disciplinas.size();
    }
}

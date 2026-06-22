package ar.edu.uade.jjoo.model;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class Atleta extends Persona{
    private String especialidad;
    private double altura;
    private double peso;
    private EstadoAtleta estado;
    private List<Entrenador> entrenadores;
    private List<Competencia> competencias;
    private List<Resultado> resultados;
    private List<Medalla> medallas;
    private List<ControlAntidoping> controlesAntidoping;
    public Atleta(int id, String nombre, String apellido, LocalDate fechaNacimiento, Genero genero, String pasaporte, Pais nacionalidad, String especialidad, double altura, double peso) {
        super(id, nombre, apellido, fechaNacimiento, genero, pasaporte, nacionalidad);
        this.especialidad = especialidad;
        this.altura = altura;
        this.peso = peso;
        this.estado = EstadoAtleta.ACTIVO;
        this.entrenadores = new ArrayList<>();
        this.competencias = new ArrayList<>();
        this.resultados = new ArrayList<>();
        this.medallas = new ArrayList<>();
        this.controlesAntidoping = new ArrayList<>();
    }
    public String getEspecialidad() {
        return especialidad;
    }
    public double getAltura() {
        return altura;
    }
    public double getPeso() {
        return peso;
    }
    public EstadoAtleta getEstado() {
        return estado;
    }
    public List<Entrenador> getEntrenadores() {
        return entrenadores;
    }
    public List<Competencia> getCompetencias() {
        return competencias;
    }
    public List<Resultado> getResultados() {
        return resultados;
    }
    public List<Medalla> getMedallas() {
        return medallas;
    }
    public List<ControlAntidoping> getControlesAntidoping() {
        return controlesAntidoping;
    }
    public void inscribirseCompetencia(Competencia competencia) {
        if (!competencias.contains(competencia)) {
            competencias.add(competencia);
        }
    }
    public void agregarEntrenador(Entrenador entrenador) {
        if (!entrenadores.contains(entrenador)) {
            entrenadores.add(entrenador);
            entrenador.asignarAtleta(this);
        }
    }
    public void agregarControlAntidoping(ControlAntidoping control) {
        if (control != null && !controlesAntidoping.contains(control)) {
            controlesAntidoping.add(control);
        }
    }
    public void eliminarEntrenador(Entrenador entrenador) {
        if (entrenadores.contains(entrenador)) {
            entrenadores.remove(entrenador);
            entrenador.removerAtleta(this);
        }
    }
    public void registrarResultado(Competencia competencia, Resultado resultado) {
        if (competencias.contains(competencia)) {
            resultados.add(resultado);
            if (resultado.getMedalla() != null) {
                medallas.add(resultado.getMedalla());
            }
        }
    }
    public int getCantidadMedallas() {
        return medallas.size();
    }
    public void quitarMedalla() {
        if (!medallas.isEmpty()) {
            medallas.remove(medallas.size() - 1);
        }
    }
    public boolean estaHabilitado() {
        return estado == EstadoAtleta.ACTIVO;
    }
    public void descalificar() {
        this.estado = EstadoAtleta.SUSPENDIDO;
    }
}

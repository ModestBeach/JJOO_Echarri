package ar.edu.uade.jjoo.model;
import java.util.List;
public class Delegacion {
    private int id;
    private Pais pais;
    private String jefeDelegacion;
    private List<Atleta> atletas;
    private List<Entrenador> entrenadores;
    public Delegacion(int id, Pais pais, String jefeDelegacion, List<Atleta> atletas, List<Entrenador> entrenadores) {
        this.id = id;
        this.pais = pais;
        this.jefeDelegacion = jefeDelegacion;
        this.atletas = atletas;
        this.entrenadores = entrenadores;
    }
    public int getId() {
        return id;
    }
    public Pais getPais() {
        return pais;
    }
    public String getJefeDelegacion() {
        return jefeDelegacion;
    }
    public List<Atleta> getAtletas() {
        return atletas;
    }
    public List<Entrenador> getEntrenadores() {
        return entrenadores;
    }
    public void agregarAtleta(Atleta atleta) {
        atletas.add(atleta);
    }
    public void eliminarAtleta(Atleta atleta) {
        atletas.remove(atleta);
    }
    public void agregarEntrenador(Entrenador entrenador) {
        entrenadores.add(entrenador);
    }
    public void eliminarEntrenador(Entrenador entrenador) {
        entrenadores.remove(entrenador);
    }
    public Atleta buscarAtleta(int idAtleta) {
        for (Atleta atleta : atletas) {
            if (atleta.getId() == idAtleta) {
                return atleta;
            }
        }
        return null;
    }
    public Entrenador buscarEntrenador(int idEntrenador) {
        for (Entrenador entrenador : entrenadores) {
            if (entrenador.getId() == idEntrenador) {
                return entrenador;
            }
        }
        return null;
    }
    public int getTotalParticipantes() {
        return atletas.size() + entrenadores.size();
    }
}

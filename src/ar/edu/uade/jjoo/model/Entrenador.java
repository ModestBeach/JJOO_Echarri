package ar.edu.uade.jjoo.model;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class Entrenador extends Persona {
    private String especializacion;
    private int experienciaAnios;
    private List<Atleta> atletasCargo;
    private String certificacion;
    public Entrenador(int id, String nombre, String apellido, LocalDate fechaNacimiento, Genero genero, String pasaporte, Pais nacionalidad, String especializacion, int experienciaAnios) {
        super(id, nombre, apellido, fechaNacimiento, genero, pasaporte, nacionalidad);
        this.especializacion = especializacion;
        this.experienciaAnios = experienciaAnios;
        this.atletasCargo = new ArrayList<>();
        this.certificacion = null;
    }
    public String getEspecializacion() {
        return especializacion;
    }
    public int getExperienciaAnios() {
        return experienciaAnios;
    }
    public List<Atleta> getAtletasCargo() {
        return atletasCargo;
    }
    public String getCertificacion() {
        return certificacion;
    }
    public void asignarAtleta(Atleta atleta) {
        if (!atletasCargo.contains(atleta)) {
            atletasCargo.add(atleta);
        }
    }
    public void removerAtleta(Atleta atleta) {
        atletasCargo.remove(atleta);
    }
    public int getCantidadAtletas() {
        return atletasCargo.size();
    }
    public Atleta buscarAtleta(int idAtleta) {
        for (Atleta atleta : atletasCargo) {
            if (atleta.getId() == idAtleta) {
                return atleta;
            }
        }
        return null;
    }
}

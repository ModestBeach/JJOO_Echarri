package ar.edu.uade.jjoo.model;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class JuegosOlimpicos {
    private String nombre;
    private int anio;
    private String ciudadSede;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private List<Pais> paises;
    private List<Deporte> deportes;
    private List<Instalacion> instalaciones;
    public JuegosOlimpicos(String nombre, int anio, String ciudadSede, LocalDate fechaInicio, LocalDate fechaFin) {
        this.nombre = nombre;
        this.anio = anio;
        this.ciudadSede = ciudadSede;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.paises = new ArrayList<>();
        this.deportes = new ArrayList<>();
        this.instalaciones = new ArrayList<>();
    }
    public String getNombre() {
        return nombre;
    }
    public int getAnio() {
        return anio;
    }
    public String getCiudadSede() {
        return ciudadSede;
    }
    public LocalDate getFechaInicio() {
        return fechaInicio;
    }
    public LocalDate getFechaFin() {
        return fechaFin;
    }
    public List<Pais> getPaises() {
        return paises;
    }
    public List<Deporte> getDeportes() {
        return deportes;
    }
    public List<Instalacion> getInstalaciones() {
        return instalaciones;
    }
    public void agregarPais(Pais pais) {
        if (!paises.contains(pais)) {
            paises.add(pais);
        }
    }
    public void agregarDeporte(Deporte deporte) {
        if (!deportes.contains(deporte)) {
            deportes.add(deporte);
        }
    }
    public void agregarInstalacion(Instalacion instalacion) {
        if (!instalaciones.contains(instalacion)) {
            instalaciones.add(instalacion);
        }
    }
    public List<Medallero> getMedallero() {
        List<Medallero> medalleros = new ArrayList<>();
        for (Pais pais : paises) {
            Medallero medallero = pais.getMedallero();
            if (medallero != null) {
                medalleros.add(medallero);
            }
        }
        return medalleros;
    }
    public Disciplina buscarDisciplina(String nombreDisciplina) {
        for (Deporte deporte : deportes) {
            for (Disciplina disciplina : deporte.getDisciplinas()) {
                if (disciplina.getNombre().equalsIgnoreCase(nombreDisciplina)) {
                    return disciplina;
                }
            }
        }
        return null;
    }
}
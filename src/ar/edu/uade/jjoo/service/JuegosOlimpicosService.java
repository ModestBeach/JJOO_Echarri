package ar.edu.uade.jjoo.service;
import ar.edu.uade.jjoo.model.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
public class JuegosOlimpicosService {
    private List<Atleta> Atletas;
    private List<Pais> Paises;
    private List<Competencia> Competencias;
    private List<Laboratorio> Laboratorios;
    private List<Deporte> Deportes;
    private List<Instalacion> Instalaciones;
    public JuegosOlimpicosService() {
        this.Atletas = new ArrayList<>();
        this.Paises = new ArrayList<>();
        this.Competencias = new ArrayList<>();
        this.Laboratorios = new ArrayList<>();
        this.Deportes = new ArrayList<>();
        this.Instalaciones = new ArrayList<>();
    }
    public List<Atleta> getAtletas() { 
        return Atletas; 
    }
    public List<Pais> getPaises() { 
        return Paises; 
    }
    public List<Competencia> getCompetencias() { 
        return Competencias; 
    }
    public List<Laboratorio> getLaboratorios() { 
        return Laboratorios; 
    }
    public List<Deporte> getDeportes() {
        return Deportes;
    }
    public List<Instalacion> getInstalaciones() {
        return Instalaciones;
    }
    public void registrarAtleta(Atleta atleta) { 
        Atletas.add(atleta); 
    }
    public void registrarPais(Pais pais) { 
        Paises.add(pais); 
    }
    public void registrarCompetencia(Competencia competencia) { 
        Competencias.add(competencia); 
    }
    public void registrarLaboratorio(Laboratorio laboratorio) { 
        Laboratorios.add(laboratorio); 
    }
    public void registrarDeporte(Deporte deporte) {
        Deportes.add(deporte);
    }
    public void registrarInstalacion(Instalacion instalacion) {
        Instalaciones.add(instalacion);
    }
    public Pais buscarPaisPorNombre(String nombre) {
        if (nombre == null) return null;
        for (Pais pais : Paises) {
            if (pais.getNombre().equalsIgnoreCase(nombre.trim())) {
                return pais;
            }
        }
        return null;
    }
    public Deporte buscarDeportePorNombre(String nombre) {
        if (nombre == null) return null;
        for (Deporte deporte : Deportes) {
            if (deporte.getNombre().equalsIgnoreCase(nombre.trim())) {
                return deporte;
            }
        }
        return null;
    }
    public Instalacion buscarInstalacionPorNombre(String nombre) {
        if (nombre == null) return null;
        for (Instalacion instalacion : Instalaciones) {
            if (instalacion.getNombre().equalsIgnoreCase(nombre.trim())) {
                return instalacion;
            }
        }
        return null;
    }
    public List<Medallero> obtenerRankingMedallero() {
        List<Medallero> ranking = new ArrayList<>();
        for (Pais pais : Paises) {
            if (pais.getMedallero() != null) {
                ranking.add(pais.getMedallero());
            }
        }
        ranking.sort(new Comparator<Medallero>() {
            @Override
            public int compare(Medallero m1, Medallero m2) {
                if (m2.getCantidadOro() != m1.getCantidadOro()) {
                    return Integer.compare(m2.getCantidadOro(), m1.getCantidadOro());
                }
                if (m2.getCantidadPlata() != m1.getCantidadPlata()) {
                    return Integer.compare(m2.getCantidadPlata(), m1.getCantidadPlata());
                }
                return Integer.compare(m2.getCantidadBronce(), m1.getCantidadBronce());
            }
        });
        return ranking;
    }
    public Atleta buscarAtletaPorId(int id) {
        for (Atleta atleta : Atletas) {
            if (atleta.getId() == id) return atleta;
        }
        return null;
    }
    public Competencia buscarCompetenciaPorNombre(String nombre) {
        for (Competencia competencia : Competencias) {
            if (competencia.getNombre().equalsIgnoreCase(nombre)) return competencia;
        }
        return null;
    }
    public Laboratorio buscarLaboratorioPorNombre(String nombre) {
        for (Laboratorio laboratorio : Laboratorios) {
            if (laboratorio.getNombre().equalsIgnoreCase(nombre)) return laboratorio;
        }
        return null;
    }
}
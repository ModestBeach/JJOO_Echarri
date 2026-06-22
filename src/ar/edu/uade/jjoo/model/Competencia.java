package ar.edu.uade.jjoo.model;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
public class Competencia {
    private int id;
    private String nombre;
    private LocalDate fecha;
    private LocalTime hora;
    private EstadoCompetencia estado;
    private Disciplina disciplina;
    private Instalacion instalacion;
    private List<Atleta> atletas;
    private List<Resultado> resultados;
    private List<Medalla> medallas;
    public Competencia(int id, String nombre, LocalDate fecha, LocalTime hora, Disciplina disciplina, Instalacion instalacion) {
        this.id = id;
        this.nombre = nombre;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = EstadoCompetencia.PENDIENTE;
        this.disciplina = disciplina;
        this.instalacion = instalacion;
        this.atletas = new ArrayList<>();
        this.resultados = new ArrayList<>();
        this.medallas = new ArrayList<>();
    }
    public int getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public LocalDate getFecha() {
        return fecha;
    }
    public LocalTime getHora() {
        return hora;
    }
    public EstadoCompetencia getEstado() {
        return estado;
    }
    public void setEstado(EstadoCompetencia estado) {
        this.estado = estado;
    }
    public Disciplina getDisciplina() {
        return disciplina;
    }
    public Instalacion getInstalacion() {
        return instalacion;
    }
    public List<Atleta> getAtletas() {
        return atletas;
    }
    public List<Resultado> getResultados() {
        return resultados;
    }
    public List<Medalla> getMedallas() {
        return medallas;
    }
    public void inscribirAtleta(Atleta atleta) {
        if (!atletas.contains(atleta)) {
            atletas.add(atleta);
        }
    }
    public void eliminarAtleta(Atleta atleta) {
        atletas.remove(atleta);
    }
    public void registrarResultado(Atleta atleta, double tiempo, double puntaje) {
        Marca marca;
        if (disciplina.getTipoMarca() instanceof MarcaTiempo) {
            marca = new MarcaTiempo(0, 0, (int) tiempo, 0);
        } else if (disciplina.getTipoMarca() instanceof MarcaPuntaje) {
            marca = new MarcaPuntaje(puntaje);
        } else if (disciplina.getTipoMarca() instanceof MarcaDistancia) {
            marca = new MarcaDistancia(puntaje);
        } else {
            marca = disciplina.getTipoMarca();
        }
        Resultado resultado = new Resultado(atleta, this, marca, 0, LocalDateTime.now());
        resultados.add(resultado);
    }
    public List<Resultado> agregarGanadores() {
        List<Resultado> ganadores = new ArrayList<>();
        resultados.sort((resultado1, resultado2) -> {
            if (resultado1.getMarca().esMejorQue(resultado2.getMarca())) {
                return -1;
            } else if (resultado2.getMarca().esMejorQue(resultado1.getMarca())) {
                return 1;
            }
            return 0;
        });
        for (int i = 0; i < Math.min(3, resultados.size()); i++) {
            ganadores.add(resultados.get(i));
            if (i == 0) {
                medallas.add(Medalla.ORO);
            } else if (i == 1) {
                medallas.add(Medalla.PLATA);
            } else if (i == 2) {
                medallas.add(Medalla.BRONCE);
            }
        }
        return ganadores;
    }
    public void agregarMedalla(Atleta atleta, Medalla medalla) {
        for (Resultado resultado : resultados) {
            if (resultado.getAtleta().equals(atleta)) {
                resultado.setMedalla(medalla);
                break;
            }
        }
    }
    public void recalcularResultados() {
        resultados.sort((resultado1, resultado2) -> {
            if (resultado1.getMarca().esMejorQue(resultado2.getMarca())) {
                return -1;
            } else if (resultado2.getMarca().esMejorQue(resultado1.getMarca())) {
                return 1;
            }
            return 0;
        });
    }
    public void terminarCompetencia() {
        estado = EstadoCompetencia.TERMINADA;
        agregarGanadores();
    }
    public void suspenderCompetencia() {
        estado = EstadoCompetencia.SUSPENDIDA;
    }
    public List<Atleta> getPodium() {
        List<Atleta> podio = new ArrayList<>();
        for (Resultado resultado : resultados) {
            if (resultado.getMedalla() != Medalla.NINGUNA) {
                podio.add(resultado.getAtleta());
            }
        }
        return podio;
    }
}

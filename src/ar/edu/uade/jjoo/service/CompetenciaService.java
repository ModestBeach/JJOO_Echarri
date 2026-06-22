package ar.edu.uade.jjoo.service;
import ar.edu.uade.jjoo.model.*;
import ar.edu.uade.jjoo.exception.*;
import java.util.Comparator;
import java.util.List;
public class CompetenciaService {
    public void programarCompetencia(Competencia competencia) throws CapacidadExcedidaException {
        if (!competencia.getInstalacion().estaDisponible()) {
            throw new CapacidadExcedidaException("La instalación " + competencia.getInstalacion().getNombre() + " no está disponible.");
        }
        competencia.getInstalacion().reservarInstalacion();
        competencia.setEstado(EstadoCompetencia.PENDIENTE);
    }
    public void inscribirAtleta(Competencia competencia, Atleta atleta) 
            throws AtletaNoHabilitadoException, InscripcionDuplicadaException, CapacidadExcedidaException {
        if (!atleta.estaHabilitado()) {
            throw new AtletaNoHabilitadoException("El atleta " + atleta.getNombre() + " " + atleta.getApellido() + " está suspendido o retirado.");
        }
        if (competencia.getAtletas().contains(atleta)) {
            throw new InscripcionDuplicadaException("El atleta ya se encuentra inscrito en esta competencia.");
        }
        if (competencia.getAtletas().size() >= competencia.getInstalacion().getCapacidad()) {
            throw new CapacidadExcedidaException("No hay cupo disponible en la instalación para esta competencia.");
        }
        competencia.getAtletas().add(atleta);
        atleta.getCompetencias().add(competencia);
    }
    public void procesarResultados(Competencia competencia, List<Resultado> resultados) {
        competencia.setEstado(EstadoCompetencia.EN_CURSO);
        resultados.sort(new Comparator<Resultado>() {
            @Override
            public int compare(Resultado r1, Resultado r2) {
                if (r1.getMarca().esMejorQue(r2.getMarca())) {
                    return -1;
                } else if (r2.getMarca().esMejorQue(r1.getMarca())) {
                    return 1;
                }
                return 0;
            }
        });
        for (int i = 0; i < resultados.size(); i++) {
            Resultado res = resultados.get(i);
            int posicion = i + 1;
            competencia.getResultados().add(res);
            Medalla medallaAsignada = Medalla.NINGUNA;
            if (posicion == 1) medallaAsignada = Medalla.ORO;
            else if (posicion == 2) medallaAsignada = Medalla.PLATA;
            else if (posicion == 3) medallaAsignada = Medalla.BRONCE;
            res.getAtleta().registrarResultado(competencia, res);
            if (medallaAsignada != Medalla.NINGUNA && res.getAtleta().getNacionalidad().getMedallero() != null) {
                res.getAtleta().getNacionalidad().getMedallero().actualizarMedallero(medallaAsignada);
            }
            res.actualizarMarca(competencia.getDisciplina());
        }
        competencia.setEstado(EstadoCompetencia.TERMINADA);
        competencia.getInstalacion().liberarInstalacion();
    }
}
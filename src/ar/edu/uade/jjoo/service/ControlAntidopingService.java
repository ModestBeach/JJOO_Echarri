package ar.edu.uade.jjoo.service;
import ar.edu.uade.jjoo.model.*;
import ar.edu.uade.jjoo.exception.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class ControlAntidopingService {
    private List<ControlAntidoping> controlesGlobales;
    public ControlAntidopingService() {
        this.controlesGlobales = new ArrayList<>();
    }
    public ControlAntidoping crearControl(int id, TipoControl tipo, Atleta atleta, Laboratorio laboratorio, String codigoMuestra, TipoMuestra tipoMuestra) 
            throws LaboratorioNoHabilitadoException {
        if (!laboratorio.isHabilitadoPorWada()) {
            throw new LaboratorioNoHabilitadoException("El laboratorio " + laboratorio.getNombre() + " no está acreditado por la WADA.");
        }
        Muestra muestra = new Muestra(codigoMuestra, tipoMuestra, LocalDate.now());
        ControlAntidoping nuevoControl = new ControlAntidoping(id, LocalDate.now(), tipo, atleta, laboratorio, muestra);
        nuevoControl.iniciarControl();
        controlesGlobales.add(nuevoControl);
        return nuevoControl;
    }
    public ResultadoAntidoping procesarAnalisis(ControlAntidoping control, boolean forzarPositivo, String sustancia) 
            throws MuestraInvalidaException, LaboratorioNoHabilitadoException {
        
        if (control.getMuestra().getEstado() == EstadoMuestra.INVALIDA || !control.getMuestra().validarIntegridad()) {
            throw new MuestraInvalidaException("La muestra física " + control.getMuestra().getCodigo() + " se encuentra adulterada o inválida.");
        }
        if (!control.getLaboratorio().isHabilitadoPorWada()) {
            throw new LaboratorioNoHabilitadoException("El laboratorio asignado perdió la certificación WADA.");
        }
        control.enviarMuestra();
        ResultadoAntidoping resultado;
        if (forzarPositivo) {
            resultado = new ResultadoPositivo(LocalDate.now(), "Sustancia prohibida detectada en el screening.", sustancia, 4.5);
        } else {
            resultado = new ResultadoNegativo(LocalDate.now(), "Muestra limpia. Parámetros normales.");
        }
        control.registrarResultado(resultado);
        if (resultado.requiereSancion()) {
            control.getAtleta().descalificar(); 
            removerMedallasPorDoping(control.getAtleta());
        }
        return resultado;
    }
    private void removerMedallasPorDoping(Atleta atleta) {
        for (Competencia competencia : atleta.getCompetencias()) {
            List<Resultado> resultados = competencia.getResultados();
            for (Resultado res : resultados) {
                if (res.getAtleta().equals(atleta)) {
                    res.setMedalla(Medalla.NINGUNA);
                }
            }
        }
        System.out.println("Se han revocado las medallas del atleta " + atleta.getNombre());
    }
    public List<ControlAntidoping> getControlesGlobales() {
        return controlesGlobales;
    }
}

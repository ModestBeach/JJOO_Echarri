package ar.edu.uade.jjoo.persistence;
import ar.edu.uade.jjoo.service.JuegosOlimpicosService;
import ar.edu.uade.jjoo.service.ControlAntidopingService;
import java.io.IOException;
public interface Persistencia {
    void guardarDatos(JuegosOlimpicosService joService, ControlAntidopingService antidopingService) throws IOException;
    void cargarDatos(JuegosOlimpicosService joService, ControlAntidopingService antidopingService) throws IOException, ClassNotFoundException;
}
package ar.edu.uade.jjoo.persistence;
import ar.edu.uade.jjoo.model.*;
import ar.edu.uade.jjoo.service.JuegosOlimpicosService;
import ar.edu.uade.jjoo.service.ControlAntidopingService;
import java.io.*;
import java.util.List;
public class FilePersistencia implements Persistencia {
    private static final String FILE_JUEGOS = "juegos_olimpicos_data.dat";
    private static final String FILE_ANTIDOPING = "antidoping_data.dat";
    @Override
    public void guardarDatos(JuegosOlimpicosService joService, ControlAntidopingService antidopingService) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_JUEGOS))) {
            oos.writeObject(joService.getAtletas());
            oos.writeObject(joService.getPaises());
            oos.writeObject(joService.getCompetencias());
            oos.writeObject(joService.getLaboratorios());
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_ANTIDOPING))) {
            oos.writeObject(antidopingService.getControlesGlobales());
        }
        System.out.println("Datos del sistema guardados");
    }
    @SuppressWarnings("unchecked")
    @Override
    public void cargarDatos(JuegosOlimpicosService joService, ControlAntidopingService antidopingService) throws IOException, ClassNotFoundException {
        File fileJuegos = new File(FILE_JUEGOS);
        File fileAntidoping = new File(FILE_ANTIDOPING);
        if (!fileJuegos.exists() || !fileAntidoping.exists()) {
            System.out.println("No se encontraron archivos de guardado previos.");
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileJuegos))) {
            List<Atleta> atletas = (List<Atleta>) ois.readObject();
            List<Pais> paises = (List<Pais>) ois.readObject();
            List<Competencia> competencias = (List<Competencia>) ois.readObject();
            List<Laboratorio> laboratorios = (List<Laboratorio>) ois.readObject();
            joService.getAtletas().clear();
            joService.getAtletas().addAll(atletas);

            joService.getPaises().clear();
            joService.getPaises().addAll(paises);

            joService.getCompetencias().clear();
            joService.getCompetencias().addAll(competencias);

            joService.getLaboratorios().clear();
            joService.getLaboratorios().addAll(laboratorios);
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileAntidoping))) {
            List<ControlAntidoping> controles = (List<ControlAntidoping>) ois.readObject();
            antidopingService.getControlesGlobales().clear();
            antidopingService.getControlesGlobales().addAll(controles);
        }
        System.out.println("Cargando archivos guardados");
    }
}
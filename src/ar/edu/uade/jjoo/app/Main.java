package ar.edu.uade.jjoo.app;
import ar.edu.uade.jjoo.model.*;
import ar.edu.uade.jjoo.exception.*;
import ar.edu.uade.jjoo.service.*;
import ar.edu.uade.jjoo.persistence.*;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static JuegosOlimpicosService joService = new JuegosOlimpicosService();
    private static CompetenciaService competenciaService = new CompetenciaService();
    private static ControlAntidopingService antidopingService = new ControlAntidopingService();
    private static Persistencia persistencia = new FilePersistencia();
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("SISTEMA DE GESTIÓN JUEGOS OLÍMPICOS & ANTIDOPING");
        System.out.println("=================================================");
        try {
            persistencia.cargarDatos(joService, antidopingService);
        } catch (Exception excepcion) {
            System.out.println("No se pudiero cargar datos anteriores (" + excepcion.getMessage() + ").");
        }
        if (joService.getPaises().isEmpty()) {
            cargarDatosDePrueba();
        }
        int opcion = -1;
        do {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1:
                        registrarPais();
                        break;
                    case 2:
                        registrarDelegacion();
                        break;
                    case 3:
                        registrarAtleta();
                        break;
                    case 4:
                        registrarEntrenador();
                        break;
                    case 5:
                        registrarDeporte();
                        break;
                    case 6:
                        registrarDisciplina();
                        break;
                    case 7:
                        registrarInstalacion();
                        break;
                    case 8:
                        crearCompetencia();
                        break;
                    case 9:
                        inscribirAtletaEnCompetencia();
                        break;
                    case 10:
                        registrarResultadoCompetencia();
                        break;
                    case 11:
                        verMedalleroOficial();
                        break;
                    case 12:
                        consultarCompetenciasPorDeporte();
                        break;
                    case 13:
                        consultarCompetenciasPorDisciplina();
                        break;
                    case 14:
                        consultarResultadosCompetencia();
                        break;
                    case 15:
                        consultarRecordsVigentes();
                        break;
                    case 16:
                        ejecutarControlAntidoping();
                        break;
                    case 0:
                        persistencia.guardarDatos(joService, antidopingService);
                        System.out.println("Saliendo. Gracias");
                        break;
                    default:
                        System.out.println("Opcion invalida");
                }
            } catch (NumberFormatException exception) {
                System.out.println("Ingrese un numero valido del menu");
            } catch (Exception excepcion) {
                System.out.println("Ocurrio un problema " + excepcion.getMessage());
                excepcion.printStackTrace();
            }
            System.out.println();
        } while (opcion != 0);
    }
    
    private static void mostrarMenu() {
        System.out.println("-------------------------------------------------");
        System.out.println("1. Registrar país");
        System.out.println("2. Registrar delegación");
        System.out.println("3. Registrar atleta");
        System.out.println("4. Registrar entrenador");
        System.out.println("5. Registrar deporte");
        System.out.println("6. Registrar disciplina");
        System.out.println("7. Registrar instalación deportiva");
        System.out.println("8. Crear competencia");
        System.out.println("9. Inscribir atleta en competencia");
        System.out.println("10. Registrar resultado de competencia");
        System.out.println("11. Consultar medallero");
        System.out.println("12. Consultar competencias por deporte");
        System.out.println("13. Consultar competencias por disciplina");
        System.out.println("14. Consultar resultados de una competencia");
        System.out.println("15. Consultar récords");
        System.out.println("16. Control antidoping");
        System.out.println("0. Guardar y salir");
        System.out.println("-------------------------------------------------");
    }

    private static void ejecutarControlAntidoping() {
        System.out.println("\nControl antidoping");
        Atleta atleta = elegirAtleta("Seleccionar atleta: ");
        if (atleta == null) {
            return;
        }

        Laboratorio lab = elegirLaboratorio("Seleccionar laboratorio: ");
        if (lab == null) {
            return;
        }

        String respuesta = pedirTexto("Resultado? (s/n): ", false);
        boolean forzarPositivo = respuesta.equalsIgnoreCase("s");

        try {
            int idControl = (int) (Math.random() * 10000);
            ControlAntidoping control = antidopingService.crearControl(
                idControl, TipoControl.SORPRESIVO, atleta, lab, "MK-" + idControl, TipoMuestra.ORINA
            );

            System.out.println("Muestra tomada y sellada");
            String sustancia = forzarPositivo ? "Eritropoyetina" : "";
            
            ResultadoAntidoping resultado = antidopingService.procesarAnalisis(control, forzarPositivo, sustancia);
            
            System.out.println("\nResultado de laboratorio:");
            System.out.println("Observaciones: " + resultado.getObservaciones());
            System.out.println("Requiere Sanción?: " + (resultado.requiereSancion() ? "Si. Atleta suspendido" : "No"));

        } catch (LaboratorioNoHabilitadoException | MuestraInvalidaException excepcion) {
            System.out.println("Error en el proceso: " + excepcion.getMessage());
        }
    }

    private static void verMedalleroOficial() {
        System.out.println("\nMedallero:");
        List<Medallero> ranking = joService.obtenerRankingMedallero();
        
        if (ranking.isEmpty()) {
            System.out.println("No hay medallas");
            return;
        }

        int puesto = 1;
        for (Medallero medallero : ranking) {
            System.out.println(puesto + "º " + medallero.getPais().getNombre() + " | Oro: " + medallero.getCantidadOro() + " | Plata: " + medallero.getCantidadPlata() + " | Bronce" + medallero.getCantidadBronce() + " | Total: " + medallero.getTotalMedallas());
            puesto++;
        }
    }
    private static int pedirEntero(String mensaje, int min, int max, boolean allowCancel) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine().trim();
            if (allowCancel && linea.equals("0")) {
                return 0;
            }
            try {
                int valor = Integer.parseInt(linea);
                if (valor < min || valor > max) {
                    System.out.println("Ingrese un número entre " + min + " y " + max + ".");
                    continue;
                }
                return valor;
            } catch (NumberFormatException excepcion) {
                System.out.println("Entrada inválida");
            }
        }
    }
    private static double pedirDouble(String mensaje, double min, double max, boolean allowCancel) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine().trim();
            if (allowCancel && linea.equals("0")) {
                return 0;
            }
            try {
                double valor = Double.parseDouble(linea);
                if (valor < min || valor > max) {
                    System.out.println("Ingrese un número entre " + min + " y " + max + ".");
                    continue;
                }
                return valor;
            } catch (NumberFormatException excepcion) {
                System.out.println("Entrada inválida");
            }
        }
    }
    private static String pedirTexto(String mensaje, boolean allowCancel) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();
            if (allowCancel && texto.equals("0")) {
                return null;
            }
            if (texto.isEmpty()) {
                System.out.println("El valor no puede ser vacio");
                continue;
            }
            return texto;
        }
    }
    private static Pais elegirPais(String titulo) {
        if (joService.getPaises().isEmpty()) {
            System.out.println("No hay países registrados");
            return null;
        }
        System.out.println("\n--- " + titulo + " ---");
        for (int i = 0; i < joService.getPaises().size(); i++) {
            Pais pais = joService.getPaises().get(i);
            System.out.println((i + 1) + ". " + pais.getNombre() + " (Código: " + pais.getCodigoCOI() + ")");
        }
        System.out.println("0. Cancelar");
        int seleccion = pedirEntero("Seleccione el país: ", 0, joService.getPaises().size(), true);
        if (seleccion == 0) {
            System.out.println("Operación cancelada.");
            return null;
        }
        return joService.getPaises().get(seleccion - 1);
    }
    private static Deporte elegirDeporte(String titulo) {
        if (joService.getDeportes().isEmpty()) {
            System.out.println("No hay deportes registrados.");
            return null;
        }
        System.out.println("\n--- " + titulo + " ---");
        for (int i = 0; i < joService.getDeportes().size(); i++) {
            Deporte deporte = joService.getDeportes().get(i);
            System.out.println((i + 1) + ". " + deporte.getNombre());
        }
        System.out.println("0. Cancelar");
        int seleccion = pedirEntero("Seleccione el deporte: ", 0, joService.getDeportes().size(), true);
        if (seleccion == 0) {
            System.out.println("Operación cancelada.");
            return null;
        }
        return joService.getDeportes().get(seleccion - 1);
    }
    private static List<Disciplina> obtenerTodasDisciplinas() {
        List<Disciplina> disciplinas = new ArrayList<>();
        for (Deporte deporte : joService.getDeportes()) {
            disciplinas.addAll(deporte.getDisciplinas());
        }
        return disciplinas;
    }
    private static Disciplina elegirDisciplina(String titulo) {
        List<Disciplina> disciplinas = obtenerTodasDisciplinas();
        if (disciplinas.isEmpty()) {
            System.out.println("No hay disciplinas");
            return null;
        }
        System.out.println("\n--- " + titulo + " ---");
        for (int i = 0; i < disciplinas.size(); i++) {
            Disciplina d = disciplinas.get(i);
            System.out.println((i + 1) + ". " + d.getNombre() + " (" + d.getDeporte().getNombre() + ")");
        }
        System.out.println("0. Cancelar");
        int seleccion = pedirEntero("Selecciona la disciplina: ", 0, disciplinas.size(), true);
        if (seleccion == 0) {
            System.out.println("Operación cancelada");
            return null;
        }
        return disciplinas.get(seleccion - 1);
    }
    private static Instalacion elegirInstalacion(String titulo) {
        if (joService.getInstalaciones().isEmpty()) {
            System.out.println("No hay instalaciones ");
            return null;
        }
        System.out.println("\n--- " + titulo + " ---");
        for (int i = 0; i < joService.getInstalaciones().size(); i++) {
            Instalacion inst = joService.getInstalaciones().get(i);
            System.out.println((i + 1) + ". " + inst.getNombre() + " - Capacidad: " + inst.getCapacidad() + " - Tipo: " + inst.getTipo());
        }
        System.out.println("0. Cancelar");
        int seleccion = pedirEntero("Seleccione la instalación: ", 0, joService.getInstalaciones().size(), true);
        if (seleccion == 0) {
            System.out.println("Operación cancelada");
            return null;
        }
        return joService.getInstalaciones().get(seleccion - 1);
    }
    private static Competencia elegirCompetencia(String titulo) {
        if (joService.getCompetencias().isEmpty()) {
            System.out.println("No hay competencias");
            return null;
        }
        System.out.println("\n--- " + titulo + " ---");
        for (int i = 0; i < joService.getCompetencias().size(); i++) {
            Competencia c = joService.getCompetencias().get(i);
            System.out.println((i + 1) + ". " + c.getNombre() + " (" + c.getDisciplina().getNombre() + ")");
        }
        System.out.println("0. Cancelar");
        int seleccion = pedirEntero("Seleccione la competencia: ", 0, joService.getCompetencias().size(), true);
        if (seleccion == 0) {
            System.out.println("Operación cancelada");
            return null;
        }
        return joService.getCompetencias().get(seleccion - 1);
    }
    private static Laboratorio elegirLaboratorio(String titulo) {
        if (joService.getLaboratorios().isEmpty()) {
            System.out.println("No hay laboratorios");
            return null;
        }
        System.out.println("\n--- " + titulo + " ---");
        for (int i = 0; i < joService.getLaboratorios().size(); i++) {
            Laboratorio l = joService.getLaboratorios().get(i);
            System.out.println((i + 1) + ". " + l.getNombre() + " (Habilitado: " + l.isHabilitadoPorWada() + ")");
        }
        System.out.println("0. Cancelar");
        int seleccion = pedirEntero("Seleccione el laboratorio: ", 0, joService.getLaboratorios().size(), true);
        if (seleccion == 0) {
            System.out.println("Operación cancelada");
            return null;
        }
        return joService.getLaboratorios().get(seleccion - 1);
    }
    private static Atleta elegirAtleta(String titulo) {
        if (joService.getAtletas().isEmpty()) {
            System.out.println("No hay atletas");
            return null;
        }
        System.out.println("\n--- " + titulo + " ---");
        for (int i = 0; i < joService.getAtletas().size(); i++) {
            Atleta atleta = joService.getAtletas().get(i);
            System.out.println((i + 1) + ". " + atleta.getNombre() + " " + atleta.getApellido() + " (" + atleta.getNacionalidad().getNombre() + ")");
        }
        System.out.println("0. Cancelar");
        int seleccion = pedirEntero("Seleccione el atleta: ", 0, joService.getAtletas().size(), true);
        if (seleccion == 0) {
            System.out.println("Operación cancelada");
            return null;
        }
        return joService.getAtletas().get(seleccion - 1);
    }
    private static void registrarPais() {
        System.out.println("\nRegistras pais:");
        String nombre = pedirTexto("Ingrese nombre del país: ", true);
        if (nombre == null) return;
        String codigo = pedirTexto("Ingrese código COI: ", true);
        if (codigo == null) return;
        String continente = pedirTexto("Ingrese continente: ", true);
        if (continente == null) return;
        Pais pais = new Pais(nombre, codigo, continente);
        joService.registrarPais(pais);
        System.out.println("País registrado: " + nombre);
    }
    private static void registrarDelegacion() {
        System.out.println("\nRegistrar delegacion:");
        Pais pais = elegirPais("Seleccionar país para delegación");
        if (pais == null) return;
        String jefe = pedirTexto("Ingrese nombre del jefe de delegación: ", true);
        if (jefe == null) return;
        Delegacion delegacion = new Delegacion(joService.getPaises().size(), pais, jefe, new ArrayList<>(), new ArrayList<>());
        pais.agregarDelegacion(delegacion);
        System.out.println("Delegación registrada para " + pais.getNombre() + ".");
    }
    private static void registrarAtleta() {
        System.out.println("\nRegistrar atleta:");
        Pais pais = elegirPais("Seleccionar país del atleta");
        if (pais == null) return;
        int id = pedirEntero("Ingrese ID del atleta (0 para cancelar): ", 1, Integer.MAX_VALUE, true);
        if (id == 0) return;
        String nombre = pedirTexto("Ingrese nombre: ", true);
        if (nombre == null) return;
        String apellido = pedirTexto("Ingrese apellido: ", true);
        if (apellido == null) return;
        int anio = pedirEntero("Ingrese año de nacimiento: ", 1900, LocalDate.now().getYear(), true);
        if (anio == 0) return;
        int mes = pedirEntero("Ingrese mes de nacimiento: ", 1, 12, false);
        int dia = pedirEntero("Ingrese día de nacimiento: ", 1, 31, false);
        LocalDate fechaNacimiento;
        try {
            fechaNacimiento = LocalDate.of(anio, mes, dia);
        } catch (DateTimeException e) {
            System.out.println("Fecha inválida. Operación cancelada");
            return;
        }
        int generoSeleccion = pedirEntero("Seleccione género 1:Masculino 2:Femenino ", 0, 2, true);
        if (generoSeleccion == 0) return;
        Genero genero = generoSeleccion == 1 ? Genero.MASCULINO : Genero.FEMENINO;
        String pasaporte = pedirTexto("Ingrese pasaporte: ", true);
        if (pasaporte == null) return;
        String especialidad = pedirTexto("Ingrese especialidad: ", true);
        if (especialidad == null) return;
        int altura = pedirEntero("Ingrese altura en cm: ", 100, 250, false);
        int peso = pedirEntero("Ingrese peso en kg: ", 30, 200, false);
        Atleta atleta = new Atleta(id, nombre, apellido, fechaNacimiento, genero, pasaporte, pais, especialidad, altura / 100.0, peso);
        joService.registrarAtleta(atleta);
        if (pais.getDelegacion() != null) {
            pais.getDelegacion().agregarAtleta(atleta);
        }
        System.out.println("Atleta registrado: " + nombre + " " + apellido);
    }
    private static void registrarEntrenador() {
        System.out.println("\nRegistrar entrenador:");
        Pais pais = elegirPais("Seleccionar país del entrenador");
        if (pais == null) return;
        int id = pedirEntero("Ingrese ID del entrenador: ", 1, Integer.MAX_VALUE, true);
        if (id == 0) return;
        String nombre = pedirTexto("Ingrese nombre: ", true);
        if (nombre == null) return;
        String apellido = pedirTexto("Ingrese apellido: ", true);
        if (apellido == null) return;
        int anio = pedirEntero("Ingrese año de nacimiento: ", 1900, LocalDate.now().getYear(), true);
        if (anio == 0) return;
        int mes = pedirEntero("Ingrese mes de nacimiento: ", 1, 12, false);
        int dia = pedirEntero("Ingrese día de nacimiento: ", 1, 31, false);
        LocalDate fechaNacimiento;
        try {
            fechaNacimiento = LocalDate.of(anio, mes, dia);
        } catch (DateTimeException e) {
            System.out.println("Fecha inválida. Operación cancelada.");
            return;
        }
        int generoSeleccion = pedirEntero("Seleccione género 1:Masculino 2:Femenino: ", 0, 3, true);
        if (generoSeleccion == 0) return;
        Genero genero = generoSeleccion == 1 ? Genero.MASCULINO : Genero.FEMENINO;
        String pasaporte = pedirTexto("Ingrese pasaporte: ", true);
        if (pasaporte == null) return;
        String especializacion = pedirTexto("Ingrese especialización: ", true);
        if (especializacion == null) return;
        int experiencia = pedirEntero("Ingrese años de experiencia: ", 0, 100, false);
        Entrenador entrenador = new Entrenador(id, nombre, apellido, fechaNacimiento, genero, pasaporte, pais, especializacion, experiencia);
        if (pais.getDelegacion() != null) {
            pais.getDelegacion().agregarEntrenador(entrenador);
        }
        System.out.println("Entrenador registrado: " + nombre + " " + apellido);
    }
    private static void registrarDeporte() {
        System.out.println("\nRegistrar deporte:");
        String nombre = pedirTexto("Ingrese nombre del deporte: ", true);
        if (nombre == null) return;
        Deporte deporte = new Deporte(nombre);
        joService.registrarDeporte(deporte);
        System.out.println("Deporte registrado: " + nombre);
    }
    private static void registrarDisciplina() {
        System.out.println("\nRegistrar disciplina:");
        Deporte deporte = elegirDeporte("Seleccionar deporte para la disciplina");
        if (deporte == null) return;
        String nombre = pedirTexto("Ingrese nombre de la disciplina: ", true);
        if (nombre == null) return;
        System.out.println("Seleccione el tipo de marca:");
        System.out.println("1. Tiempo");
        System.out.println("2. Distancia");
        System.out.println("3. Puntaje");
        int tipoMarca = pedirEntero("Opción: ", 1, 3, true);
        if (tipoMarca == 0) return;
        Marca marcaTipo;
        switch (tipoMarca) {
            case 1:
                marcaTipo = new MarcaTiempo(0, 0, 0, 0);
                break;
            case 2:
                marcaTipo = new MarcaDistancia(0.0);
                break;
            default:
                marcaTipo = new MarcaPuntaje(0.0);
                break;
        }
        Disciplina disciplina = new Disciplina(nombre, marcaTipo, deporte);
        deporte.agregarDisciplina(disciplina);
        System.out.println("Disciplina registrada: " + nombre + " para " + deporte.getNombre());
    }
    private static void registrarInstalacion() {
        System.out.println("\nRegistrar instalacion");
        String nombre = pedirTexto("Ingrese nombre: ", true);
        if (nombre == null) return;
        String ubicacion = pedirTexto("Ingrese ubicación: ", true);
        if (ubicacion == null) return;
        int capacidad = pedirEntero("Ingrese capacidad: ", 1, 10000, false);
        System.out.println("Seleccione tipo de instalación:");
        System.out.println("1. Pists");
        System.out.println("2. Natatorio");
        System.out.println("3. Estadio");
        int tipo = pedirEntero("Opción: ", 1, 3, true);
        if (tipo == 0) return;
        TipoInstalacion tipoInstalacion = tipo == 1 ? TipoInstalacion.PISTA : tipo == 2 ? TipoInstalacion.NATATORIO : TipoInstalacion.ESTADIO;
        Instalacion instalacion = new Instalacion(nombre, ubicacion, capacidad, tipoInstalacion);
        joService.registrarInstalacion(instalacion);
        System.out.println("Instalación registrada: " + nombre);
    }
    private static void crearCompetencia() {
        System.out.println("\nCrear competencia");
        Disciplina disciplina = elegirDisciplina("Seleccionar disciplina");
        if (disciplina == null) return;
        Instalacion instalacion = elegirInstalacion("Seleccionar instalación");
        if (instalacion == null) return;
        String nombre = pedirTexto("Ingrese nombre de la competencia: ", true);
        if (nombre == null) return;
        int idCompetencia = joService.getCompetencias().size() + 1;
        Competencia competencia = new Competencia(idCompetencia, nombre, LocalDate.now(), LocalTime.now(), disciplina, instalacion);
        disciplina.agregarCompetencia(competencia);
        joService.registrarCompetencia(competencia);
        System.out.println("Competencia creada: " + nombre);
    }
    private static void inscribirAtletaEnCompetencia() {
        System.out.println("\nInscribir atleta:");
        Atleta atleta = elegirAtleta("Seleccionar atleta");
        if (atleta == null) return;
        Competencia competencia = elegirCompetencia("Seleccionar competencia");
        if (competencia == null) return;
        try {
            competenciaService.inscribirAtleta(competencia, atleta);
            System.out.println(atleta.getNombre() + " fue inscrito en " + competencia.getNombre());
        } catch (AtletaNoHabilitadoException | InscripcionDuplicadaException | CapacidadExcedidaException e) {
            System.out.println("No se pudo inscribir al atleta: " + e.getMessage());
        }
    }
    private static void registrarResultadoCompetencia() {
        System.out.println("\nRegistrar resultado de competencia");
        Competencia competencia = elegirCompetencia("Seleccionar competencia");
        if (competencia == null) return;
        if (competencia.getAtletas().isEmpty()) {
            System.out.println("La competencia no tiene atletas inscritos.");
            return;
        }
        if (!competencia.getResultados().isEmpty()) {
            System.out.println("Ya existen resultados registrados para esta competencia.");
            return;
        }
        System.out.println("Ingrese la marca para cada atleta según el tipo de disciplina.");
        List<Resultado> resultados = new ArrayList<>();
        for (Atleta atleta : competencia.getAtletas()) {
            Marca marca;
            Marca tipoMarca = competencia.getDisciplina().getTipoMarca();
            if (tipoMarca instanceof MarcaTiempo) {
                int segundos = pedirEntero("Marca de " + atleta.getNombre() + " " + atleta.getApellido() + " en segundos: ", 0, 10000, false);
                marca = new MarcaTiempo(0, 0, segundos, 0);
            } else if (tipoMarca instanceof MarcaDistancia) {
                double distancia = pedirDouble("Marca de " + atleta.getNombre() + " " + atleta.getApellido() + " en metros: ", 0.0, 100000.0, false);
                marca = new MarcaDistancia(distancia);
            } else {
                double puntaje = pedirDouble("Marca de " + atleta.getNombre() + " " + atleta.getApellido() + " en puntos: ", 0.0, 1000.0, false);
                marca = new MarcaPuntaje(puntaje);
            }
            resultados.add(new Resultado(atleta, competencia, marca, 0, LocalDateTime.now()));
        }
        competenciaService.procesarResultados(competencia, resultados);
        System.out.println("Resultados registrados y podio calculado para " + competencia.getNombre());
    }
    private static void consultarCompetenciasPorDeporte() {
        System.out.println("\nConsultar competencias por deporte");
        Deporte deporte = elegirDeporte("Seleccionar deporte");
        if (deporte == null) return;
        if (deporte.getDisciplinas().isEmpty()) {
            System.out.println("El deporte no tiene disciplinas registradas.");
            return;
        }
        System.out.println("Competencias del deporte " + deporte.getNombre() + ":");
        for (Disciplina disciplina : deporte.getDisciplinas()) {
            for (Competencia competencia : disciplina.getCompetencias()) {
                System.out.println("- " + competencia.getNombre() + " (" + disciplina.getNombre() + ")");
            }
        }
    }
    private static void consultarCompetenciasPorDisciplina() {
        System.out.println("\nConsultar competencias por disciplina");
        Disciplina disciplina = elegirDisciplina("Seleccionar disciplina");
        if (disciplina == null) return;
        if (disciplina.getCompetencias().isEmpty()) {
            System.out.println("La disciplina no tiene competencias registradas.");
            return;
        }
        System.out.println("Competencias de " + disciplina.getNombre() + ":");
        for (Competencia competencia : disciplina.getCompetencias()) {
            System.out.println("- " + competencia.getNombre() + " (Instalación: " + competencia.getInstalacion().getNombre() + ")");
        }
    }
    private static void consultarResultadosCompetencia() {
        System.out.println("\nConsultar resultados de una competencia");
        Competencia competencia = elegirCompetencia("Seleccionar competencia");
        if (competencia == null) return;
        if (competencia.getResultados().isEmpty()) {
            System.out.println("No hay resultados registrados para esta competencia.");
            return;
        }
        System.out.println("Resultados de " + competencia.getNombre() + ":");
        for (Resultado resultado : competencia.getResultados()) {
            System.out.println("Atleta: " + resultado.getAtleta().getNombre() + " " + resultado.getAtleta().getApellido() + " | Marca: " + resultado.getMarca().valorFormateado() + " | Medalla: " + (resultado.getMedalla() != null ? resultado.getMedalla() : "Ninguna"));
        }
    }
    private static void consultarRecordsVigentes() {
        System.out.println("\nConsultar records");
        List<Disciplina> disciplinas = obtenerTodasDisciplinas();
        if (disciplinas.isEmpty()) {
            System.out.println("No hay disciplinas registradas.");
            return;
        }
        for (Disciplina d : disciplinas) {
            ar.edu.uade.jjoo.model.Record record = d.getRecordActual();
            if (record != null) {
                System.out.println(d.getNombre() + " - " + record.getMarca().valorFormateado() + " por " + record.getAtleta().getNombre() + " " + record.getAtleta().getApellido());
            } else {
                System.out.println(d.getNombre() + " - Sin récord vigente");
            }
        }
    }
    private static void cargarDatosDePrueba() {
        Pais argentina = new Pais("Argentina", "ARG", "América");
        Pais jamaica = new Pais("Jamaica", "JAM", "América");
        Delegacion delArg = new Delegacion(1, argentina, "Jefe ARG", new ArrayList<>(), new ArrayList<>());
        Delegacion delJam = new Delegacion(2, jamaica, "Jefe JAM", new ArrayList<>(), new ArrayList<>());
        argentina.agregarDelegacion(delArg);
        jamaica.agregarDelegacion(delJam);
        joService.registrarPais(argentina);
        joService.registrarPais(jamaica);
        Atleta a1 = new Atleta(101, "Franco", "Colapinto", LocalDate.of(2003, 5, 27), Genero.MASCULINO, "ARG123", argentina, "Velocidad", 1.82, 70.0);
        Atleta a2 = new Atleta(102, "Usain", "Bolt", LocalDate.of(1986, 8, 21), Genero.MASCULINO, "JAM999", jamaica, "Velocidad", 1.95, 94.0);
        joService.registrarAtleta(a1);
        joService.registrarAtleta(a2);
        Instalacion estacio = new Instalacion("Estadio Olímpico Nacional", "Zona Central", 5, TipoInstalacion.ESTADIO);
        Deporte atletismo = new Deporte("Atletismo");
        Disciplina cienMetros = new Disciplina("100m llanos", new MarcaTiempo(0, 0, 0, 0), atletismo);
        Competencia carrera = new Competencia(1, "Final 100m Masculino", LocalDate.now(), LocalTime.now(), cienMetros, estacio);
        cienMetros.agregarCompetencia(carrera);
        joService.registrarCompetencia(carrera);
        Laboratorio labClave = new Laboratorio("Laboratorio de Buenos Aires", argentina, true);
        Laboratorio labTrucho = new Laboratorio("Laboratorio Calitos y cia.", jamaica, false);
        joService.registrarLaboratorio(labClave);
        joService.registrarLaboratorio(labTrucho);
    }
}
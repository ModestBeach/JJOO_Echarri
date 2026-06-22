package ar.edu.uade.jjoo.model;
import java.time.LocalDate;
public abstract class Persona {
    private int id;
    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento;
    private Genero genero;
    private String pasaporte;
    private Pais nacionalidad;
    public Persona(int id, String nombre, String apellido, LocalDate fechaNacimiento, Genero genero, String pasaporte, Pais nacionalidad) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.pasaporte = pasaporte;
        this.nacionalidad = nacionalidad;
    }
    public int getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    public Genero getGenero() {
        return genero;
    }
    public String getPasaporte() {
        return pasaporte;
    }
    public Pais getNacionalidad() {
        return nacionalidad;
    }
    public int calcularEdad() {
        return LocalDate.now().getYear() - fechaNacimiento.getYear();
    }
    public boolean validarDocumentacion() {
        return pasaporte != null && !pasaporte.isEmpty();
    }
}

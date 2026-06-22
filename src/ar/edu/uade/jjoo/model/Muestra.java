package ar.edu.uade.jjoo.model;
import java.time.LocalDate;
public class Muestra {
    private String codigo;
    private TipoMuestra tipo;
    private LocalDate fechaExtraccion;
    private EstadoMuestra estado;
    public Muestra(String codigo, TipoMuestra tipo, LocalDate fechaExtraccion) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.fechaExtraccion = fechaExtraccion;
        this.estado = EstadoMuestra.RECOLECTADA;
    }
    public String getCodigo() {
        return codigo;
    }
    public TipoMuestra getTipo() {
        return tipo;
    }
    public LocalDate getFechaExtraccion() {
        return fechaExtraccion;
    }
    public void setEstado(EstadoMuestra estado) {
        this.estado = estado;
    }
    public EstadoMuestra getEstado() {
        return estado;
    }
    public void sellarMuestra() {
        this.estado = EstadoMuestra.SELLADA;
    }
    public void enviarLaboratorio(Laboratorio laboratorio) {
        if (laboratorio != null) {
            this.estado = EstadoMuestra.EN_LABORATORIO;
            laboratorio.registrarMuestra(this);
        }
    }
    public boolean validarIntegridad() {
        return this.estado != EstadoMuestra.INVALIDA && this.codigo != null;
    }
}
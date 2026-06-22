package ar.edu.uade.jjoo.model;

public class Medallero {
    private Pais pais;
    private int cantidadOro;
    private int cantidadPlata;
    private int cantidadBronce;
    public Medallero(Pais pais) {
        this.pais = pais;
        this.cantidadOro = 0;
        this.cantidadPlata = 0;
        this.cantidadBronce = 0;
    }
    public Pais getPais() {
        return pais;
    }
    public int getCantidadOro() {
        return cantidadOro;
    }
    public int getCantidadPlata() {
        return cantidadPlata;
    }
    public int getCantidadBronce() {
        return cantidadBronce;
    }
    public int calcularPuntaje() {
        return cantidadOro * 3 + cantidadPlata * 2 + cantidadBronce;
    }
    public int getTotalMedallas() {
        return cantidadOro + cantidadPlata + cantidadBronce;
    }
    public void actualizarMedallero(Medalla medalla) {
        switch (medalla) {
            case ORO:
                cantidadOro++;
                break;
            case PLATA:
                cantidadPlata++;
                break;
            case BRONCE:
                cantidadBronce++;
                break;
            default:
                break;
        }
    }
}

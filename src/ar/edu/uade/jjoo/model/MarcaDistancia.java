package ar.edu.uade.jjoo.model;
public class MarcaDistancia extends Marca {
    private double metros;
    public MarcaDistancia(double metros) {
        this.metros = metros;
    }
    public double getMetros() {
        return metros;
    }
    @Override
    public boolean esMejorQue(Marca otraMarca) {
        if (otraMarca instanceof MarcaDistancia) {
            return this.metros > ((MarcaDistancia) otraMarca).getMetros();
        }
        return false;
    }
    @Override
    public String valorFormateado() {
        return metros + " metros";
    }
}
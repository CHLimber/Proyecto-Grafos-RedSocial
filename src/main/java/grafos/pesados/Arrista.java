package grafos.pesados;

/**
 *
 * @author Limber
 */
public class Arrista implements Comparable<Arrista> {
    int posDeOrigen;
    int posDeDestino;
    double costo;

    public Arrista(int posDeOrigen, int posDeDestino, double costo) {
        this.posDeOrigen = posDeOrigen;
        this.posDeDestino = posDeDestino;
        this.costo = costo;
    }

    public int getPosDeOrigen() {
        return posDeOrigen;
    }

    public void setPosDeOrigen(int posDeOrigen) {
        this.posDeOrigen = posDeOrigen;
    }

    public int getPosDeDestino() {
        return posDeDestino;
    }

    public void setPosDeDestino(int posDeDestino) {
        this.posDeDestino = posDeDestino;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }
    
    @Override
    public int compareTo(Arrista o) {
        return Double.compare(this.costo, o.costo);
    }
}

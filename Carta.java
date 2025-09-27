public class Carta {
    public enum Figura {
        CORAZONES, DIAMANTES, TREBOLES, PICAS
    }
    private int valor;
    private Figura figura;

    public Carta(int valor, Figura figura) {
        this.valor = valor;
        this.figura = figura;
    }

    public int getValor() {
        return valor;
    }

    public Figura getFigura() {
        return figura;
    }

    @Override
    public String toString() {
        if (valor == 1) {
            return "As de " + figura;
        } else if (valor == 11) {
            return "J de " + figura;
        } else if (valor == 12) {
            return "Q de " + figura;
        } else if (valor == 13) {
            return "K de " + figura;
        } else {
            return valor + " de " + figura;
        }
    }

    
}
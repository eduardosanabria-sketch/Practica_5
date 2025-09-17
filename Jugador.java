import java.util.ArrayList;

public class Jugador {
    private String nombre;
    private ArrayList<Carta> mano;
    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public void recibirMano(ArrayList<Carta> manoRecibida) {
    if (mano == null) {
        mano = new ArrayList<>();
    }
    mano.addAll(manoRecibida);
    }

    public void mostrarMano() {
        System.out.println("Mano de " + nombre + ":");
        for (Carta carta : mano) {
            System.out.println(carta);
        }
    }
/* 
    public void tirarCarta(int indice) {
        if (indice >= 0 && indice < mano.size()) {
            Carta cartaTirada = mano.remove(indice);
            System.out.println(nombre + " ha tirado: " + cartaTirada);
        } else {
            System.out.println("Índice inválido. No se puede tirar la carta.");
        }
    }
*/
    public void regresarCartaAlMazo(int indice, Mazo mazo) {
    if (indice >= 0 && indice < mano.size()) {
        Carta carta = mano.remove(indice);
        mazo.regresarCarta(carta);
        System.out.println(nombre + " regresó: " + carta);
    } else {
        System.out.println("Índice inválido. No se puede regresar la carta.");
    }
}


    public String getNombre() {
        return nombre;
    }
    public ArrayList<Carta> getMano() {
        return mano;
    }


}

import java.util.ArrayList;
import java.util.Collections;

public class Mazo {
    private ArrayList<Carta> mazo;
    private ArrayList <Carta> cartasEntregar;
    public Mazo() {    
        mazo = new ArrayList<Carta>();
        for (int i=1; i<=13; i++){
            mazo.add(new Carta(i, Carta.Figura.CORAZONES));
            mazo.add(new Carta(i, Carta.Figura.DIAMANTES));
            mazo.add(new Carta(i, Carta.Figura.TREBOLES));   
            mazo.add(new Carta(i, Carta.Figura.PICAS));

        }
    
    }
    public ArrayList<Carta> getMazo() {
        return mazo;
    }
    public void barajar() {
        Collections.shuffle(mazo);
    }

    public void ordenar() {
        Collections.sort(mazo, (c1, c2) -> {
            if (c1.getFigura().equals(c2.getFigura())) {
                return Integer.compare(c1.getValor(), c2.getValor());
            } else {
                return c1.getFigura().compareTo(c2.getFigura());
            }
        });
    }
    
        public ArrayList<Carta> entregar (int n){
        cartasEntregar = new ArrayList<Carta>();
        Carta cartaTemp;
        for(int i=0; i<=n-1; i++){
            cartaTemp=mazo.get(i);
            cartasEntregar.add(cartaTemp);
            mazo.remove(i);
            }
        return cartasEntregar;
    }

    public void regresarCarta(Carta carta) {
    mazo.add(carta);
}

    public int cartasRestantes(){
        return mazo.size();
    }
    
    public void mostrarMazo() {
        for (Carta carta : mazo) {
            System.out.println(carta);
        }
    }
}

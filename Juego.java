
import java.util.ArrayList;

public class Juego {
    public static void main(String[] args) {
        Mazo mazo = new Mazo();
        ArrayList<Jugador> jugadores = new ArrayList<>();
        jugadores.add(new Jugador("Jugador 1"));
        jugadores.add(new Jugador("Jugador 2"));
        jugadores.add(new Jugador("Jugador 3"));
        jugadores.add(new Jugador("Jugador 4"));
        mazo.barajar();
        for (Jugador jugador : jugadores) {
            jugador.recibirMano(mazo.entregar(7));
        }

         for (Jugador jugador : jugadores) {
            jugador.mostrarMano();
        }

        jugadores.get(0).regresarCartaAlMazo(0, mazo);
        System.out.println("Cartas restantes en el mazo: " + mazo.cartasRestantes());

        mazo.ordenar();
        mazo.mostrarMazo();
       
    }
}

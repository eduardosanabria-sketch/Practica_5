import java.awt.*;

public class Visualizador {

    public void dibujarCarta(Carta carta, Posicion posicion) {
        int ancho = 60;
        int alto = 90;
        Canvas canvas = Canvas.getCanvas();

      
      
        canvas.draw(this, "white", new Rectangle(posicion.getX(), posicion.getY(), ancho, alto));

        // Determina el emoji según la figura
        String emoji = "";
        switch (carta.getFigura()) {
            case CORAZONES: emoji = "♥️"; break;
            case DIAMANTES: emoji = "♦️"; break;
            case TREBOLES:  emoji = "♣️"; break;
            case PICAS:     emoji = "♠️"; break;
        }

        // Determina el valor (A, 2-10, J, Q, K)
        String valor;
        switch (carta.getValor()) {
            case 1: valor = "A"; break;
            case 11: valor = "J"; break;
            case 12: valor = "Q"; break;
            case 13: valor = "K"; break;
            default: valor = String.valueOf(carta.getValor());
        }

      
        
        if(carta.getFigura() == Carta.Figura.CORAZONES || carta.getFigura() == Carta.Figura.DIAMANTES) {
            canvas.drawTexto(emoji, posicion.getX() + ancho / 2-11  , posicion.getY()  + alto/2 +8, "red",30);
            canvas.drawTexto(valor, posicion.getX() +3, posicion.getY()  + 12, "red", 12);
        canvas.drawTexto(valor, posicion.getX() + ancho - 12, posicion.getY()  + alto - 3, "red",12);

        }else{
            canvas.drawTexto(emoji, posicion.getX() + ancho / 2-11  , posicion.getY()  + alto/2 +8 , "black",30);
            canvas.drawTexto(valor, posicion.getX() +3, posicion.getY()  + 12, "black",12);

        canvas.drawTexto(valor, posicion.getX() + ancho - 12, posicion.getY() + alto - 3, "black",12);
        }
        
    }
}

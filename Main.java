public class Main {
    public static void main(String[] args) {
        /* 
        Square square = new Square();
        square.changeColor("blue");
        square.makeVisible();
        Circle circle = new Circle();
        circle.changeColor("red");
        circle.makeVisible();
        Person person = new Person();
        person.changeColor("green");
        person.makeVisible();

        Canvas canvas = Canvas.getCanvas();
        canvas.drawTexto("HOLA", 20, 20, "blue");
        */
        Visualizador visualizador = new Visualizador();
        Carta carta = new Carta(1, Carta.Figura.CORAZONES);
        visualizador.dibujarCarta(carta, new Posicion(90, 20));
    }
}
   

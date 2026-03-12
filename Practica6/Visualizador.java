public class Visualizador {
    
    public static void carta(Carta c, Posicion p) {
        int x = p.getX();
        int y = p.getY();

        // 1. Dibujar el fondo de la carta
        Rectangulo fondo = new Rectangulo(60, 90, x, y);
        fondo.changeColor("white");
        fondo.makeVisible();

        // 2. Determinar color y símbolo
        String colorFrente = "black";
        String simbolo = "";

        switch (c.getTipo().toLowerCase()) {
            case "corazones": 
                colorFrente = "red"; simbolo = "♥"; break;
            case "diamantes": 
                colorFrente = "red"; simbolo = "♦"; break;
            case "tréboles": 
            case "treboles": 
                colorFrente = "black"; simbolo = "♣"; break;
            case "picas": 
                colorFrente = "black"; simbolo = "♠"; break;
            default: 
                simbolo = "?"; break;
        }

        String valorStr = c.getNombreValor();

        // 3. Crear los textos CON PARÁMETROS (Texto, X, Y)
        Texto textoValorArriba = new Texto(valorStr, x + 5, y + 20);
        textoValorArriba.changeColor(colorFrente);
        textoValorArriba.makeVisible();

        Texto textoSimbolo = new Texto(simbolo, x + 23, y + 55);
        textoSimbolo.changeColor(colorFrente);
        textoSimbolo.makeVisible();

        Texto textoValorAbajo = new Texto(valorStr, x + 40, y + 85);
        textoValorAbajo.changeColor(colorFrente);
        textoValorAbajo.makeVisible();
    }
}
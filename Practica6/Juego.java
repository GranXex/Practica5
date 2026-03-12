
import java.util.List;

public class Juego {
    
    public static void main(String[] args) {
        System.out.println("--- INICIANDO PRUEBA DEL SISTEMA ---");
        
        Mazo mazo = new Mazo();
        mazo.barajar();

        Jugador jugador1 = new Jugador("Alice");
        Jugador jugador2 = new Jugador("Bob");
        jugador2.nombre = "Roberto"; // Prueba del atributo público

        int cartasPorJugador = 5;
        jugador1.asignarCartas(mazo.repartir(cartasPorJugador));
        jugador2.asignarCartas(mazo.repartir(cartasPorJugador));

        System.out.println(jugador1.toString());
        System.out.println(jugador2.toString());

        // --- INICIO DE INTERFAZ GRÁFICA ---
        System.out.println("\nDesplegando cartas en la interfaz gráfica...");
        
        // Renderizar Cartas del Jugador 1 (Fila Superior)
        int posX = 50;
        List<Carta> manoJ1 = jugador1.getMano();
        for (Carta c : manoJ1) {
            Visualizador.carta(c, new Posicion(posX, 50));
            posX += 80; // Separación entre cartas
        }

        // Renderizar Cartas del Jugador 2 (Fila Inferior)
        posX = 50; // Reiniciar posición X
        List<Carta> manoJ2 = jugador2.getMano();
        for (Carta c : manoJ2) {
            Visualizador.carta(c, new Posicion(posX, 180));
            posX += 80;
        }
        // --- FIN DE INTERFAZ GRÁFICA ---

        System.out.println("Revisa la ventana gráfica para ver las cartas.");
    }
}
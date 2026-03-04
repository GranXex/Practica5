package pract5;
import java.util.List;

/**
 * Clase principal que gestiona la ejecución de las pruebas y la lógica del programa.
 */
public class Juego {
    
    public static void main(String[] args) {
        System.out.println("--- INICIANDO PRUEBA DEL SISTEMA ---");
        
        // 1. Crear el mazo y barajarlo
        Mazo mazo = new Mazo();
        System.out.println("Mazo creado. Cartas en el mazo: " + mazo.getCartasRestantes());
        
        mazo.barajar();
        System.out.println("Mazo barajado.");

        // 2. Crear jugadores
        Jugador jugador1 = new Jugador("Alice");
        Jugador jugador2 = new Jugador("Bob");
        
        // Se demuestra el acceso directo al atributo público 'nombre'
        jugador2.nombre = "Roberto"; 

        // 3. Repartir cartas
        int cartasPorJugador = 5;
        System.out.println("\nRepartiendo " + cartasPorJugador + " cartas a cada jugador...");
        jugador1.asignarCartas(mazo.repartir(cartasPorJugador));
        jugador2.asignarCartas(mazo.repartir(cartasPorJugador));

        // 4. Mostrar información de jugadores
        System.out.println(jugador1.toString());
        System.out.println(jugador2.toString());
        System.out.println("Cartas restantes en el mazo tras repartir: " + mazo.getCartasRestantes());

        // 5. Gestionar el mazo (regresar cartas)
        System.out.println("\nJugadores regresan sus cartas al mazo...");
        List<Carta> cartasDevueltasJ1 = jugador1.deshacerseDeCartas();
        List<Carta> cartasDevueltasJ2 = jugador2.deshacerseDeCartas();

        for (Carta c : cartasDevueltasJ1) {
            mazo.agregarCarta(c);
        }
        for (Carta c : cartasDevueltasJ2) {
            mazo.agregarCarta(c);
        }

        // 6. Desplegar estado del mazo
        System.out.println("Cartas restantes en el mazo tras recuperarlas: " + mazo.getCartasRestantes());
        System.out.println("Estado de los jugadores:");
        System.out.println(jugador1.toString());
        System.out.println(jugador2.toString());
        
        // Prueba de restablecer
        System.out.println("\nRestableciendo mazo a su estado inicial...");
        mazo.restablecerMazo();
        System.out.println("Cartas en el mazo: " + mazo.getCartasRestantes());
    }
}
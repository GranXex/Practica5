package pract5;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;

public class JugadorTest {

    @Test
    void testAsignarCartas() {
        Jugador jugador = new Jugador("Gloriana"); // Usando tu nombre preferido
        List<Carta> nuevasCartas = Arrays.asList(new Carta("Espadas", 1), new Carta("Oros", 12));
        jugador.asignarCartas(nuevasCartas);
        
        assertTrue(jugador.toString().contains("A de Espadas"), "La mano debe contener las cartas asignadas.");
        assertTrue(jugador.toString().contains("Q de Oros"), "La mano debe contener las cartas asignadas.");
    }

    @Test
    void testDeshacerseDeCartas() {
        Jugador jugador = new Jugador("Mike");
        jugador.asignarCartas(Arrays.asList(new Carta("Picas", 7)));
        
        List<Carta> devueltas = jugador.deshacerseDeCartas();
        assertEquals(1, devueltas.size());
        assertTrue(jugador.toString().contains("[]"), "La mano del jugador debe quedar vacía.");
    }

    @Test
    void testToString() {
        Jugador jugador = new Jugador("Santiago");
        String resultado = jugador.toString();
        assertNotNull(resultado);
        assertTrue(resultado.contains("Santiago"), "El toString debe incluir el nombre del jugador.");
    }
}
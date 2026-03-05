package pract5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class MazoTest {
    private Mazo mazo;

    @BeforeEach
    void setUp() {
        mazo = new Mazo();
    }

    @Test
    void testAgregarCarta() {
        int inicial = mazo.getCartasRestantes();
        mazo.agregarCarta(new Carta("Copas", 5));
        assertEquals(inicial + 1, mazo.getCartasRestantes(), "El mazo debe aumentar al agregar una carta.");
    }

    @Test
    void testBarajar() {
        // Obtenemos una copia del estado inicial
        String estadoInicial = mazo.repartir(5).toString();
        mazo.restablecerMazo();
        mazo.barajar();
        String estadoPostBarajar = mazo.repartir(5).toString();
        
        // Aunque estadísticamente podría ser igual, en un mazo de 52 es casi imposible
        assertNotEquals(estadoInicial, estadoPostBarajar, "El orden de las cartas debería cambiar tras barajar.");
    }

    @Test
    void testGetCartasRestantes() {
        assertEquals(52, mazo.getCartasRestantes());
        mazo.quitarCarta();
        assertEquals(51, mazo.getCartasRestantes());
    }

    @Test
    void testQuitarCarta() {
        Carta carta = mazo.quitarCarta();
        assertNotNull(carta, "No debe retornar null si hay cartas.");
        assertEquals(51, mazo.getCartasRestantes());
    }

    @Test
    void testRepartir() {
        List<Carta> mano = mazo.repartir(10);
        assertEquals(10, mano.size(), "Debe repartir exactamente 10 cartas.");
        assertEquals(42, mazo.getCartasRestantes(), "El mazo debe disminuir proporcionalmente.");
    }

    @Test
    void testRestablecerMazo() {
        mazo.repartir(20);
        mazo.restablecerMazo();
        assertEquals(52, mazo.getCartasRestantes(), "El mazo debe volver a 52 cartas.");
    }
}
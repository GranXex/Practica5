package pract5;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class PruebasSuiteTest {

    @Test
    public void testCreacionYBarajeoMazo() {
        Mazo mazo = new Mazo();
        assertEquals(52, mazo.getCartasRestantes(), "El mazo debe tener 52 cartas al crearse.");
    }

    @Test
    public void testRepartirCartas() {
        Mazo mazo = new Mazo();
        List<Carta> mano = mazo.repartir(5);
        assertEquals(5, mano.size(), "Se deben repartir 5 cartas.");
        assertEquals(47, mazo.getCartasRestantes(), "El mazo debe quedar con 47 cartas.");
    }

    @Test
    public void testJugadorAsignarYDeshacer() {
        Jugador jugador = new Jugador("Test");
        Mazo mazo = new Mazo();
        jugador.asignarCartas(mazo.repartir(3));
        
        List<Carta> devueltas = jugador.deshacerseDeCartas();
        assertEquals(3, devueltas.size(), "El jugador debe devolver 3 cartas.");
    }
}
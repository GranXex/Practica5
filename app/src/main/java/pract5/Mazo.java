package pract5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa un mazo de cartas de 52 cartas (4 tipos, 13 valores).
 */
public final class Mazo {
    private List<Carta> cartas;
    private static final String[] TIPOS = {"Corazones", "Tréboles", "Diamantes", "Picas"};

    /**
     * Constructor que inicializa el mazo con 52 cartas.
     */
    public Mazo() {
        restablecerMazo();
    }

    /**
     * Restablece el mazo a su configuración inicial de 52 cartas ordenadas.
     */
    public void restablecerMazo() {
        cartas = new ArrayList<>();
        for (String tipo : TIPOS) {
            for (int valor = 1; valor <= 13; valor++) {
                cartas.add(new Carta(tipo, "K", 0));
            }
        }
    }

    /**
     * Baraja las cartas del mazo de forma aleatoria.
     */
    public void barajar() {
        Collections.shuffle(cartas);
    }

    /**
     * Reparte un número determinado de cartas.
     * @param numeroCartas Cantidad de cartas a repartir.
     * @return Una lista de cartas sacadas del mazo.
     */
    public List<Carta> repartir(int numeroCartas) {
        List<Carta> mano = new ArrayList<>();
        for (int i = 0; i < numeroCartas; i++) {
            if (!cartas.isEmpty()) {
                mano.add(quitarCarta()); // Se apoya en el método de gestionar la pila
            }
        }
        return mano;
    }

    /**
     * Gestiona la pila: Agrega una carta de regreso al mazo (al final).
     * @param carta La carta a regresar al mazo.
     */
    public void agregarCarta(Carta carta) {
        if (carta != null) {
            cartas.add(carta);
        }
    }

    /**
     * Gestiona la pila: Quita y devuelve la carta en la parte superior del mazo.
     * @return La carta removida del mazo o null si está vacío.
     */
    public Carta quitarCarta() {
        if (!cartas.isEmpty()) {
            return cartas.remove(0); // Saca la primera carta de la pila
        }
        return null;
    }

    /**
     * Muestra el estado actual del mazo.
     * @return La cantidad de cartas restantes en el mazo.
     */
    public int getCartasRestantes() {
        return cartas.size();
    }
}
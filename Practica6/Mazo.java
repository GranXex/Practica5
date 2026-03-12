import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Mazo {
    private List<Carta> cartas;
    private static final String[] TIPOS = {"Corazones", "Tréboles", "Diamantes", "Picas"};

    public Mazo() {
        restablecerMazo();
    }

    public void restablecerMazo() {
        cartas = new ArrayList<>();
        for (String tipo : TIPOS) {
            for (int valor = 1; valor <= 13; valor++) {
                // CORRECCIÓN: Se le pasa la variable "valor" en lugar de 0
                cartas.add(new Carta(tipo, valor)); 
            }
        }
    }

    public void barajar() {
        Collections.shuffle(cartas);
    }

    public List<Carta> repartir(int numeroCartas) {
        List<Carta> mano = new ArrayList<>();
        for (int i = 0; i < numeroCartas; i++) {
            if (!cartas.isEmpty()) {
                mano.add(quitarCarta());
            }
        }
        return mano;
    }

    public void agregarCarta(Carta carta) {
        if (carta != null) {
            cartas.add(carta);
        }
    }

    public Carta quitarCarta() {
        if (!cartas.isEmpty()) {
            return cartas.remove(0);
        }
        return null;
    }

    public int getCartasRestantes() {
        return cartas.size();
    }
}
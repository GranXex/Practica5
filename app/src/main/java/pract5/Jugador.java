package pract5;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa a un jugador que participa en el juego.
 */
public class Jugador {
    // El requerimiento exige que el atributo pueda ser accesado directamente
    public String nombre; 
    private final List<Carta> mano;

    /**
     * Constructor del jugador.
     * @param nombre Nombre del jugador.
     */
    public Jugador(String nombre) {
        this.nombre = nombre;
        this.mano = new ArrayList<>();
    }

    /**
     * Asigna una lista de cartas a la mano del jugador.
     * @param cartas Lista de cartas repartidas.
     */
    public void asignarCartas(List<Carta> cartas) {
        this.mano.addAll(cartas);
    }

    /**
     * Permite al jugador deshacerse de todas sus cartas.
     * @return La lista de cartas que tenía en la mano para regresarlas al mazo.
     */
    public List<Carta> deshacerseDeCartas() {
        List<Carta> cartasDevueltas = new ArrayList<>(this.mano);
        this.mano.clear();
        return cartasDevueltas;
    }

    /**
     * Regresa la información del jugador.
     * @return Cadena con el nombre y las cartas en la mano.
     */
    @Override
    public String toString() {
        return "Jugador: " + nombre + " | Cartas en mano: " + mano.toString();
    }
}
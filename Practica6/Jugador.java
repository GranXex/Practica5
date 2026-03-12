
import java.util.ArrayList;
import java.util.List;

public class Jugador {
    public String nombre; // Requerimiento directo
    private final List<Carta> mano;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.mano = new ArrayList<>();
    }

    public void asignarCartas(List<Carta> cartas) {
        this.mano.addAll(cartas);
    }

    public List<Carta> deshacerseDeCartas() {
        List<Carta> cartasDevueltas = new ArrayList<>(this.mano);
        this.mano.clear();
        return cartasDevueltas;
    }

    // NUEVO MÉTODO: Permite consultar las cartas sin modificar la referencia original
    public List<Carta> getMano() {
        return new ArrayList<>(mano);
    }

    @Override
    public String toString() {
        return "Jugador: " + nombre + " | Cartas en mano: " + mano.toString();
    }
}
package pract5;
public class Carta {
    private int valor = 0;
    private final String tipo; // Representa la figura/palo (corazones, picas, etc.)

    /**
     * Constructor para inicializar los atributos de la carta.
     * @param valor El valor numérico de la carta (1-13).
     * @param tipo El tipo o figura de la carta.
     * @param valor 
     */
    public Carta(String tipo, String k, int valor) {
        this.valor = valor;
        this.tipo = tipo;
    }

    public int getValor() {
        return valor;
    }

    public String getTipo() {
        return tipo;
    }

    /**
     * Regresa la representación en cadena de la carta.
     * @return Una cadena con el formato "Valor de Tipo" (Ej. "A de corazones").
     */
    @Override
    public String toString() {
        String nombreValor = switch (valor) {
            case 1 -> "A";
            case 11 -> "J";
            case 12 -> "Q";
            case 13 -> "K";
            default -> String.valueOf(valor);
        };
        return nombreValor + " de " + tipo;
    }
}
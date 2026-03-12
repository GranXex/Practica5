public class Carta {
    private int valor;
    private final String tipo; // Corazones, Tréboles, Diamantes, Picas

    /**
     * Constructor modificado y corregido.
     */
    public Carta(String tipo, int valor) {
        this.tipo = tipo;
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }

    public String getTipo() {
        return tipo;
    }

    /**
     * Nuevo método para obtener la representación en texto del valor numérico
     * (útil tanto para consola como para el Visualizador gráfico).
     */
    public String getNombreValor() {
        return switch (valor) {
            case 1 -> "A";
            case 11 -> "J";
            case 12 -> "Q";
            case 13 -> "K";
            default -> String.valueOf(valor);
        };
    }

    @Override
    public String toString() {
        return getNombreValor() + " de " + tipo;
    }
}
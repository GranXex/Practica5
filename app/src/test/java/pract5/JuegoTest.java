package pract5;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JuegoTest {
    @Test
    void testMain() {
        // Verifica que el flujo principal del juego corra sin errores (excepciones)
        assertDoesNotThrow(() -> {
            Juego.main(new String[]{});
        }, "El método main debe ejecutarse sin lanzar excepciones.");
    }
}
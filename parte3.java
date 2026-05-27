public class Verificador {

    public boolean isPar(int numero) {
        return numero % 2 == 0;
    }

    public boolean isPositivo(int numero) {
        return numero > 0;
    }
}
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VerificadorTest {

    @Test
    public void testNumerosPares() {
        Verificador verificador = new Verificador();
        assertTrue(verificador.isPar(4));
        assertTrue(verificador.isPar(0));
        assertFalse(verificador.isPar(7));
    }

    @Test
    public void testNumerosPositivosENegativos() {
        Verificador verificador = new Verificador();
        assertTrue(verificador.isPositivo(10));
        assertFalse(verificador.isPositivo(-5));
        assertFalse(verificador.isPositivo(0)); // Zero é neutro
    }
}

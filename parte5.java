public class Temperatura {

    public double celsiusParaFahrenheit(double celsius) {
        return (celsius * 1.8) + 32.0;
    }

    public boolean isAlta(double celsius) {
        return celsius > 30.0;
    }
}
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TemperaturaTest {

    @Test
    public void testCelsiusParaFahrenheit() {
        Temperatura temp = new Temperatura();
        assertEquals(32.0, temp.celsiusParaFahrenheit(0), 0.001);
        assertEquals(100.4, temp.celsiusParaFahrenheit(38.0), 0.001);
        assertEquals(-40.0, temp.celsiusParaFahrenheit(-40.0), 0.001);
    }

    @Test
    public void testVerificarTemperaturaAlta() {
        Temperatura temp = new Temperatura();
        assertTrue(temp.isAlta(30.1));
        assertTrue(temp.isAlta(40.0));
        assertFalse(temp.isAlta(30.0));
        assertFalse(temp.isAlta(15.5));
    }
}

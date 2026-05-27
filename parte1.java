public class Produto {

    public double calcularDesconto(double valor) {
        return valor - (valor * 0.10);
    }

    public boolean verificarFreteGratis(double valor) {
        return valor > 100.0;
    }
}
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProdutoTest {

    @Test
    public void testCalcularDesconto() {
        Produto produto = new Produto();
        // O terceiro parâmetro é o delta de tolerância para comparação de doubles
        assertEquals(90.0, produto.calcularDesconto(100.0), 0.001); 
        assertEquals(45.0, produto.calcularDesconto(50.0), 0.001);
    }

    @Test
    public void testVerificarFreteGratis() {
        Produto produto = new Produto();
        assertTrue(produto.verificarFreteGratis(100.01));
        assertFalse(produto.verificarFreteGratis(100.0));
        assertFalse(produto.verificarFreteGratis(50.0));
    }
}

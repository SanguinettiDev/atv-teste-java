public class Aluno {

    public double calcularMedia(double nota1, double nota2) {
        return (nota1 + nota2) / 2.0;
    }

    public boolean isAprovado(double media) {
        return media >= 7.0;
    }
}
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AlunoTest {

    @Test
    public void testCalcularMedia() {
        Aluno aluno = new Aluno();
        assertEquals(7.5, aluno.calcularMedia(7.0, 8.0), 0.001);
        assertEquals(5.0, aluno.calcularMedia(4.0, 6.0), 0.001);
    }

    @Test
    public void testSituacaoAprovacao() {
        Aluno aluno = new Aluno();
        assertTrue(aluno.isAprovado(7.0));
        assertTrue(aluno.isAprovado(8.5));
        assertFalse(aluno.isAprovado(6.9));
        assertFalse(aluno.isAprovado(4.0));
    }
}

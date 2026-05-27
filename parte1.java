public class Produto {

    public double calcularDesconto(double valor) {
        return valor - (valor * 0.10);
    }

    public boolean verificarFreteGratis(double valor) {
        return valor > 100.0;
    }
}

package OCP_SOLUCAO;

public class DescontoSazonal implements EstrategiaDeDesconto {
    @Override
    public double aplicar(double valorBruto) {
        System.out.println("Aplicando Desconto: SAZONAL (5%)");
        return valorBruto * 0.95;
    }
}

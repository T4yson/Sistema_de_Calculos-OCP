package OCP_SOLUCAO;

public class DescontoAniversario implements EstrategiaDeDesconto {
    @Override
    public double aplicar(double valorBruto) {
        System.out.println("Aplicando NOVO Desconto: ANIVERSÁRIO (20%)");
        return valorBruto * 0.80;
    }
}
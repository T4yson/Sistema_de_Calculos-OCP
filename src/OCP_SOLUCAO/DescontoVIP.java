package OCP_SOLUCAO;

public class DescontoVIP implements EstrategiaDeDesconto {
    @Override
    public double aplicar(double valorBruto) {
        System.out.println("Aplicando Desconto: VIP (15%)");
        return valorBruto * 0.85;
    }
}

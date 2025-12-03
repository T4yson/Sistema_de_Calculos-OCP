package OCP_SOLUCAO;

public class DescontoCupom implements EstrategiaDeDesconto {
    @Override
    public double aplicar(double valorBruto) {
        System.out.println("Aplicando Desconto: CUPOM (10%)");
        return valorBruto * 0.90;
    }
}


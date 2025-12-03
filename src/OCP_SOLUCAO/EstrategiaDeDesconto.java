package OCP_SOLUCAO;

public interface EstrategiaDeDesconto {
    /**
     * Aplica o desconto ao valor bruto.
     * @param valorBruto O valor total do pedido antes do desconto.
     * @return O valor final a ser pago (Valor Bruto - Desconto).
     * */
    double aplicar(double valorBruto);
}
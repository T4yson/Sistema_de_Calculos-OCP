package OCP_SOLUCAO;

public class CalculadoraDeDesconto {
    /**
     * OCP: Recebe a estratégia como argumento (Injeção de Dependência).
     * @param valorBruto O valor total do pedido.
     * @param estrategia A implementação específica do desconto a ser usado.
     * @return O valor final calculado pela estratégia.
     * */
    public double calcular(double valorBruto, EstrategiaDeDesconto estrategia) {
        return estrategia.aplicar(valorBruto);
    }
}
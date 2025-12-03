package OCP_SOLUCAO;

public class Aplicacao {
    public static void main(String[] args) {
        CalculadoraDeDesconto calculadora = new CalculadoraDeDesconto();
        double valorPedido = 100.0;

        EstrategiaDeDesconto estrategiaCupom = new DescontoCupom();
        double valorFinalCupom = calculadora.calcular(valorPedido, estrategiaCupom);
        System.out.printf("Valor Bruto: %.2f | Valor Final (CUPOM): %.2f\n",
                valorPedido, valorFinalCupom);

        System.out.println("----------------------------------");

        EstrategiaDeDesconto estrategiaAniversario = new DescontoAniversario();
        double valorFinalAniversario = calculadora.calcular(valorPedido, estrategiaAniversario);
        System.out.printf("Valor Bruto: %.2f | Valor Final (ANIVERSÁRIO): %.2f\n",
                valorPedido, valorFinalAniversario);
    }
}
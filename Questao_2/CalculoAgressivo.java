package Questao_2;

public class CalculoAgressivo implements EstrategiaCalculo {
    @Override
    public void calcularRisco(double patrimonio, double rendaMensal) {
        System.out.println("--- Modo Agressivo ---");
        double alavancagemPermitida = rendaMensal * 12;
        System.out.println("Alavancagem permitida até: R$ " + alavancagemPermitida);
        System.out.println("Resultado: Perfil Alto Risco (Ações e Criptoativos).");
    }
}
package Questao_2;

public class CalculoModerado implements EstrategiaCalculo {
    @Override
    public void calcularRisco(double patrimonio, double rendaMensal) {
        System.out.println("--- Modo Moderado ---");
        double capacidadeRisco = patrimonio * 0.5;
        System.out.println("Capacidade de aposta: R$ " + capacidadeRisco);
        System.out.println("Resultado: Perfil Médio Risco (Fundos Multimercado).");
    }
}
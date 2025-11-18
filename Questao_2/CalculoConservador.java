package Questao_2;

public class CalculoConservador implements EstrategiaCalculo {
    @Override
    public void calcularRisco(double patrimonio, double rendaMensal) {
        System.out.println("--- Modo Conservador ---");
        if (patrimonio > 50000 && rendaMensal > 2000) {
            System.out.println("Resultado: Perfil Baixo Risco (Aprovado para Tesouro Direto).");
        } else {
            System.out.println("Resultado: Perfil Poupança (Restrito).");
        }
    }
}

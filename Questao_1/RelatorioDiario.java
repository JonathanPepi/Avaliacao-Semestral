package Questao_1;

public class RelatorioDiario implements Relatorio {
    @Override
    public void prepararDados() {
        System.out.println("[Diário] Buscando logs das últimas 24 horas...");
    }

    @Override
    public void gerarCabecalho() {
        System.out.println("--- RELATÓRIO OPERACIONAL DIÁRIO ---");
    }

    @Override
    public void exibirConteudo() {
        System.out.println("Status: Operação Normal. Entregas: 100%.");
    }
}
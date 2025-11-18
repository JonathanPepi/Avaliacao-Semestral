package Questao_1;

public class RelatorioEmergencial implements Relatorio {
    @Override
    public void prepararDados() {
        System.out.println("[Emergencial] CONECTANDO API DE URGÊNCIA...");
    }

    @Override
    public void gerarCabecalho() {
        System.out.println("!!! RELATÓRIO DE INCIDENTE CRÍTICO !!!");
    }

    @Override
    public void exibirConteudo() {
        System.out.println("Status: ALERTA VERMELHO. Rota 4 bloqueada.");
    }
}
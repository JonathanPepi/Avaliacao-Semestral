package Questao_1;

public abstract class LogisticaFactory {

    protected abstract Relatorio criarRelatorio();

    public void processarRelatorio() {
        Relatorio relatorio = criarRelatorio();

        relatorio.prepararDados();
        relatorio.gerarCabecalho();
        relatorio.exibirConteudo();
        System.out.println("-------------------------------------------------");
    }
}
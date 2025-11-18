package Questao_1;

public class DiarioFactory extends LogisticaFactory {
    @Override
    protected Relatorio criarRelatorio() {
        return new RelatorioDiario();
    }
}

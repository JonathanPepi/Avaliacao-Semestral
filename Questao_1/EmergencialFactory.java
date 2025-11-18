package Questao_1;

public class EmergencialFactory extends LogisticaFactory {
    @Override
    protected Relatorio criarRelatorio() {
        return new RelatorioEmergencial();
    }
}

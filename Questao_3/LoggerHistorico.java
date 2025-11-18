package Questao_3;

public class LoggerHistorico implements Observador {
    @Override
    public void atualizar(float temperatura, float umidade, int indicePoluicao) {
        System.out.println("[Log] Gravando registro no banco de dados: "
                + System.currentTimeMillis() + " - T:" + temperatura);
    }
}

package Questao_3;

public class SistemaAlerta implements Observador {
    @Override
    public void atualizar(float temperatura, float umidade, int indicePoluicao) {
        if (indicePoluicao > 100) {
            System.out.println("[Alerta] PERIGO! Nível de poluição crítico! Ativando sirenes.");
        }
        if (temperatura > 40.0) {
            System.out.println("[Alerta] CUIDADO! Calor extremo detectado.");
        }
    }
}

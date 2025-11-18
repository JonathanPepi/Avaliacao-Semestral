package Questao_3;

public class PainelControle implements Observador {
    @Override
    public void atualizar(float temperatura, float umidade, int indicePoluicao) {
        System.out.println("[Painel] Atualizando display...");
        System.out.printf("   Temp: %.1f°C | Umidade: %.1f%% | Poluição: %d\n",
                temperatura, umidade, indicePoluicao);
    }
}

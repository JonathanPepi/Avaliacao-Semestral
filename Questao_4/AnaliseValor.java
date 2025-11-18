package Questao_4;

public class AnaliseValor extends Verificador {
    private static final double LIMITE_MAXIMO = 10000.00;

    @Override
    public boolean validar(Transacao t) {
        System.out.println("[Check 1] Analisando valor...");

        if (t.getValor() > LIMITE_MAXIMO) {
            System.out.println("X FRAUDE DETECTADA: Valor R$ " + t.getValor() + " acima do limite permitido.");
            return false; // Quebra a cadeia
        }

        return verificarProximo(t);
    }
}
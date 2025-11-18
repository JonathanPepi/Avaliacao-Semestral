package Questao_4;

public class AnaliseLocalizacao extends Verificador {
    @Override
    public boolean validar(Transacao t) {
        System.out.println("[Check 2] Analisando geolocalização...");

        if (t.getLocalizacao().equalsIgnoreCase("Exterior")) {
            System.out.println("X FRAUDE DETECTADA: Transação do exterior bloqueada preventivamente.");
            return false; // Quebra a cadeia
        }

        return verificarProximo(t);
    }
}
package Questao_4;

public class AnaliseDispositivo extends Verificador {
    @Override
    public boolean validar(Transacao t) {
        System.out.println("[Check 3] Analisando dispositivo...");

        if (t.getDispositivo().equalsIgnoreCase("Desconhecido")) {
            System.out.println("X FRAUDE DETECTADA: Dispositivo não reconhecido.");
            return false; // Quebra a cadeia
        }

        return verificarProximo(t);
    }
}

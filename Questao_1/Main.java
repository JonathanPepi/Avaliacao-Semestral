package Questao_1;

public class Main {
    public static void main(String[] args) {
        System.out.println("SISTEMA DE LOGÍSTICA INICIADO\n");

        LogisticaFactory fabrica1 = new DiarioFactory();
        fabrica1.processarRelatorio();

        LogisticaFactory fabrica2 = new EmergencialFactory();
        fabrica2.processarRelatorio();
    }
}
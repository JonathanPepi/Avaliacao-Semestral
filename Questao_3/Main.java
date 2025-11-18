package Questao_3;

public class Main {
    public static void main(String[] args) {
        SensorAmbiental sensor = new SensorAmbiental();

        PainelControle painel = new PainelControle();
        SistemaAlerta alerta = new SistemaAlerta();
        LoggerHistorico logger = new LoggerHistorico();

        sensor.inscrever(painel);
        sensor.inscrever(alerta);
        sensor.inscrever(logger);

        sensor.setMedicoes(25.0f, 60.0f, 40);

        sensor.setMedicoes(42.0f, 30.0f, 150);

        System.out.println("\n>> Removendo o módulo de Log...");
        sensor.desinscrever(logger);

        sensor.setMedicoes(22.0f, 65.0f, 30);
    }
}
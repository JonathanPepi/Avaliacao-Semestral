package Questao_3;

import java.util.ArrayList;
import java.util.List;

public class SensorAmbiental implements Sujeito {
    private List<Observador> observadores;
    private float temperatura;
    private float umidade;
    private int indicePoluicao;

    public SensorAmbiental() {
        this.observadores = new ArrayList<>();
    }

    @Override
    public void inscrever(Observador observador) {
        observadores.add(observador);
    }

    @Override
    public void desinscrever(Observador observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores() {
        for (Observador obs : observadores) {
            obs.atualizar(this.temperatura, this.umidade, this.indicePoluicao);
        }
    }

    public void setMedicoes(float temperatura, float umidade, int indicePoluicao) {
        this.temperatura = temperatura;
        this.umidade = umidade;
        this.indicePoluicao = indicePoluicao;

        System.out.println("\n>> Sensor: Novos dados detectados! Notificando módulos...");
        notificarObservadores();
    }
}
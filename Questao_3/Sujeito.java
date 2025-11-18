package Questao_3;

public interface Sujeito {
    void inscrever(Observador observador);
    void desinscrever(Observador observador);
    void notificarObservadores();
}
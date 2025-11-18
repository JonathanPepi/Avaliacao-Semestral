package Questao_4;

public class Transacao {
    private int id;
    private double valor;
    private String localizacao;
    private String dispositivo;

    public Transacao(int id, double valor, String localizacao, String dispositivo) {
        this.id = id;
        this.valor = valor;
        this.localizacao = localizacao;
        this.dispositivo = dispositivo;
    }

    // Getters
    public double getValor() { return valor; }
    public String getLocalizacao() { return localizacao; }
    public String getDispositivo() { return dispositivo; }
    public int getId() { return id; }
}
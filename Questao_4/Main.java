package Questao_4;

public class Main {
    public static void main(String[] args) {
        Verificador v1_Valor = new AnaliseValor();
        Verificador v2_Local = new AnaliseLocalizacao();
        Verificador v3_Device = new AnaliseDispositivo();

        v1_Valor.setProximo(v2_Local);
        v2_Local.setProximo(v3_Device);

        System.out.println("\n--- Testando Transação 1 (Válida) ---");
        Transacao t1 = new Transacao(101, 500.00, "Brasil", "iPhone 13");
        v1_Valor.validar(t1);

        System.out.println("\n--- Testando Transação 2 (Valor Alto) ---");
        Transacao t2 = new Transacao(102, 50000.00, "Brasil", "Samsung S22");
        v1_Valor.validar(t2);

        System.out.println("\n--- Testando Transação 3 (Local Suspeito) ---");
        Transacao t3 = new Transacao(103, 200.00, "Exterior", "iPhone 13");
        v1_Valor.validar(t3);
    }
}
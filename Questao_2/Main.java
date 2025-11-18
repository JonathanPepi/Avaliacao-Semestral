package Questao_2;

public class Main {
    public static void main(String[] args) {
        double patrimonio = 100000.00;
        double renda = 5000.00;

        AnalisadorInvestimento analisador = new AnalisadorInvestimento(new CalculoConservador());
        analisador.analisarCliente(patrimonio, renda);


        analisador.setEstrategia(new CalculoModerado());
        analisador.analisarCliente(patrimonio, renda);

        analisador.setEstrategia(new CalculoAgressivo());
        analisador.analisarCliente(patrimonio, renda);
    }
}
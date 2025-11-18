package Questao_2;

public class AnalisadorInvestimento {

    private EstrategiaCalculo estrategia;

    public AnalisadorInvestimento(EstrategiaCalculo estrategiaInicial) {
        this.estrategia = estrategiaInicial;
    }

    public void setEstrategia(EstrategiaCalculo novaEstrategia) {
        this.estrategia = novaEstrategia;
        System.out.println("\n>> Estratégia de cálculo atualizada.");
    }

    public void analisarCliente(double patrimonio, double rendaMensal) {
        if (estrategia == null) {
            System.out.println("Nenhuma estratégia de cálculo definida!");
            return;
        }
        estrategia.calcularRisco(patrimonio, rendaMensal);
    }
}
package Questao_4;

public abstract class Verificador {
    protected Verificador proximo;

    public void setProximo(Verificador proximo) {
        this.proximo = proximo;
    }

    protected boolean verificarProximo(Transacao t) {
        if (proximo == null) {
            System.out.println(">> Transação #" + t.getId() + " APROVADA! Todas as verificações passaram.");
            return true;
        }
        return proximo.validar(t);
    }

    public abstract boolean validar(Transacao t);
}
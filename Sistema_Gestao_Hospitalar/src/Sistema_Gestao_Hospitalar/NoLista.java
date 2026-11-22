package Sistema_Gestao_Hospitalar;

public class NoLista {
    private Consulta dado;
    private NoLista proximo;

    public NoLista(Consulta dado) {
        this.dado = dado;
        this.proximo = null;
    }

    public Consulta getDado() {
        return dado;
    }

    public NoLista getProximo() {
        return proximo;
    }

    public void setProximo(NoLista proximo) {
        this.proximo = proximo;
    }
}

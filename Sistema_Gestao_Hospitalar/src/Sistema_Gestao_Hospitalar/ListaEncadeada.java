package Sistema_Gestao_Hospitalar;

public class ListaEncadeada {
    private NoLista inicio;
    private int tamanho;

    public ListaEncadeada() {
        this.inicio = null;
        this.tamanho = 0;
    }

    public void adicionar(Consulta consulta) {
        NoLista novo = new NoLista(consulta);
        if (inicio == null) {
            inicio = novo;
        } else {
            NoLista atual = inicio;
            while (atual.getProximo() != null) {
                atual = atual.getProximo();
            }
            atual.setProximo(novo);
        }
        tamanho++;
    }

    public Consulta buscar(String data) {
        NoLista atual = inicio;
        while (atual != null) {
            if (atual.getDado().getData().equals(data)) {
                return atual.getDado();
            }
            atual = atual.getProximo();
        }
        return null;
    }

    public boolean remover(String data) {
        if (inicio == null) {
            return false;
        }
        if (inicio.getDado().getData().equals(data)) {
            inicio = inicio.getProximo();
            tamanho--;
            return true;
        }
        NoLista atual = inicio;
        while (atual.getProximo() != null) {
            if (atual.getProximo().getDado().getData().equals(data)) {
                atual.setProximo(atual.getProximo().getProximo());
                tamanho--;
                return true;
            }
            atual = atual.getProximo();
        }
        return false;
    }

    public void listar() {
        if (inicio == null) {
            System.out.println("Nenhuma consulta registrada.");
            return;
        }
        NoLista atual = inicio;
        int posicao = 1;
        while (atual != null) {
            System.out.println(posicao + ". " + atual.getDado());
            atual = atual.getProximo();
            posicao++;
        }
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public int getTamanho() {
        return tamanho;
    }
}

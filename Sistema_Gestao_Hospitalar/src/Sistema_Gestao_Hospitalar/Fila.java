package Sistema_Gestao_Hospitalar;

public class Fila {
    private NoFila inicio;
    private int tamanho;

    public Fila() {
        this.inicio = null;
        this.tamanho = 0;
    }

    public void adicionar(Paciente paciente, int prioridade) {
        NoFila novo = new NoFila(paciente, prioridade);
        if (inicio == null || prioridade < inicio.getPrioridade()) {
            novo.setProximo(inicio);
            inicio = novo;
        } else {
            NoFila atual = inicio;
            while (atual.getProximo() != null && atual.getProximo().getPrioridade() <= prioridade) {
                atual = atual.getProximo();
            }
            novo.setProximo(atual.getProximo());
            atual.setProximo(novo);
        }
        tamanho++;
    }

    public Paciente primeiro() {
        if (inicio == null) {
            return null;
        }
        return inicio.getPaciente();
    }

    public Paciente remover() {
        if (inicio == null) {
            return null;
        }
        Paciente paciente = inicio.getPaciente();
        inicio = inicio.getProximo();
        tamanho--;
        return paciente;
    }

    public Paciente buscar(int prontuario) {
        NoFila atual = inicio;
        while (atual != null) {
            if (atual.getPaciente().getProntuario() == prontuario) {
                return atual.getPaciente();
            }
            atual = atual.getProximo();
        }
        return null;
    }

    public boolean removerPorProntuario(int prontuario) {
        if (inicio == null) {
            return false;
        }
        if (inicio.getPaciente().getProntuario() == prontuario) {
            inicio = inicio.getProximo();
            tamanho--;
            return true;
        }
        NoFila atual = inicio;
        while (atual.getProximo() != null) {
            if (atual.getProximo().getPaciente().getProntuario() == prontuario) {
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
            System.out.println("A fila de espera está vazia.");
            return;
        }
        NoFila atual = inicio;
        int posicao = 1;
        while (atual != null) {
            System.out.println(posicao + "º - " + atual.getPaciente().getNome()
                    + " (prontuário " + atual.getPaciente().getProntuario() + ") - "
                    + descricaoPrioridade(atual.getPrioridade()));
            atual = atual.getProximo();
            posicao++;
        }
    }

    public static String descricaoPrioridade(int prioridade) {
        if (prioridade == 1) {
            return "Emergência";
        }
        if (prioridade == 2) {
            return "Urgente";
        }
        return "Normal";
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public int getTamanho() {
        return tamanho;
    }
}

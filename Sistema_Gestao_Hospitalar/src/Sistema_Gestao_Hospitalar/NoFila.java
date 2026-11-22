package Sistema_Gestao_Hospitalar;

public class NoFila {
    private Paciente paciente;
    private int prioridade;
    private NoFila proximo;

    public NoFila(Paciente paciente, int prioridade) {
        this.paciente = paciente;
        this.prioridade = prioridade;
        this.proximo = null;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public NoFila getProximo() {
        return proximo;
    }

    public void setProximo(NoFila proximo) {
        this.proximo = proximo;
    }
}

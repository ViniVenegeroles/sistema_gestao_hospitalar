package Sistema_Gestao_Hospitalar;

public class NoArvore {
    private Paciente paciente;
    private NoArvore esquerda;
    private NoArvore direita;

    public NoArvore(Paciente paciente) {
        this.paciente = paciente;
        this.esquerda = null;
        this.direita = null;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public NoArvore getEsquerda() {
        return esquerda;
    }

    public void setEsquerda(NoArvore esquerda) {
        this.esquerda = esquerda;
    }

    public NoArvore getDireita() {
        return direita;
    }

    public void setDireita(NoArvore direita) {
        this.direita = direita;
    }
}

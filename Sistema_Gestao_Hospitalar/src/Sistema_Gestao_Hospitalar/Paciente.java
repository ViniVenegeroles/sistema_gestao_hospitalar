package Sistema_Gestao_Hospitalar;

public class Paciente {
    private int prontuario;
    private String nome;
    private int idade;
    private ListaEncadeada historico;

    public Paciente(int prontuario, String nome, int idade) {
        this.prontuario = prontuario;
        this.nome = nome;
        this.idade = idade;
        this.historico = new ListaEncadeada();
    }

    public int getProntuario() {
        return prontuario;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public ListaEncadeada getHistorico() {
        return historico;
    }

    public String toString() {
        return "Prontuário: " + prontuario + " | Nome: " + nome + " | Idade: " + idade;
    }
}

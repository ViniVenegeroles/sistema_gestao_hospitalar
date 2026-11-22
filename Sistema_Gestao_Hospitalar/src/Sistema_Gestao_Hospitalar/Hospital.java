package Sistema_Gestao_Hospitalar;

public class Hospital {
    private ArvoreBinariaBusca pacientes;
    private Fila filaEmergencia;

    public Hospital() {
        this.pacientes = new ArvoreBinariaBusca();
        this.filaEmergencia = new Fila();
    }

    public boolean cadastrarPaciente(int prontuario, String nome, int idade) {
        return pacientes.inserir(new Paciente(prontuario, nome, idade));
    }

    public Paciente buscarPaciente(int prontuario) {
        return pacientes.buscar(prontuario);
    }

    public boolean removerPaciente(int prontuario) {
        if (pacientes.buscar(prontuario) == null) {
            return false;
        }
        filaEmergencia.removerPorProntuario(prontuario);
        return pacientes.remover(prontuario);
    }

    public void listarPacientes() {
        pacientes.percursos();
    }

    public String entrarNaFila(int prontuario, int prioridade) {
        Paciente paciente = pacientes.buscar(prontuario);
        if (paciente == null) {
            return "Paciente não encontrado no cadastro.";
        }
        if (filaEmergencia.buscar(prontuario) != null) {
            return "Paciente já está na fila de espera.";
        }
        filaEmergencia.adicionar(paciente, prioridade);
        return "Paciente " + paciente.getNome() + " adicionado à fila como "
                + Fila.descricaoPrioridade(prioridade) + ".";
    }

    public boolean sairDaFila(int prontuario) {
        return filaEmergencia.removerPorProntuario(prontuario);
    }

    public void listarFila() {
        filaEmergencia.listar();
    }

    public Paciente proximoDaFila() {
        return filaEmergencia.primeiro();
    }

    public Paciente atenderProximo(Consulta consulta) {
        Paciente paciente = filaEmergencia.remover();
        if (paciente != null) {
            paciente.getHistorico().adicionar(consulta);
        }
        return paciente;
    }

    public void listarHistorico(int prontuario) {
        Paciente paciente = pacientes.buscar(prontuario);
        if (paciente == null) {
            System.out.println("Paciente não encontrado no cadastro.");
            return;
        }
        System.out.println("Histórico de " + paciente.getNome() + ":");
        paciente.getHistorico().listar();
    }

    public boolean removerConsulta(int prontuario, String data) {
        Paciente paciente = pacientes.buscar(prontuario);
        if (paciente == null) {
            return false;
        }
        return paciente.getHistorico().remover(data);
    }

    public Consulta buscarConsulta(int prontuario, String data) {
        Paciente paciente = pacientes.buscar(prontuario);
        if (paciente == null) {
            return null;
        }
        return paciente.getHistorico().buscar(data);
    }
}

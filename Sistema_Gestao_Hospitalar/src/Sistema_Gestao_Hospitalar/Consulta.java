package Sistema_Gestao_Hospitalar;

public class Consulta {
    private String data;
    private String medico;
    private String diagnostico;

    public Consulta(String data, String medico, String diagnostico) {
        this.data = data;
        this.medico = medico;
        this.diagnostico = diagnostico;
    }

    public String getData() {
        return data;
    }

    public String getMedico() {
        return medico;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public String toString() {
        return "Data: " + data + " | Médico: " + medico + " | Diagnóstico: " + diagnostico;
    }
}

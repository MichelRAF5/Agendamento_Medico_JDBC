package entities;

public final class Paciente extends Pessoa {
    private String cpfPaciente;
    private String nomePaciente;
    private String sobrenomesPaciente;

    public Paciente(String cpfPaciente, String nome, String sobrenomes) {
        this.cpfPaciente = cpfPaciente;
        super(nome, sobrenomes);
    }

    public String getCpfPaciente() {
        return cpfPaciente;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public String getSobrenomesPaciente() {
        return sobrenomesPaciente;
    }

}

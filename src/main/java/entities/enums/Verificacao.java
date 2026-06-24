package entities.enums;

public enum Verificacao {
    // Pacientes:
    PACIENTE_ENCONTRADO("O paciente foi localizado no sistema."),
    PACIENTE_NAO_ENCONTRADO("Nenhum paciente cadastrado com os dados informados."),
    PACIENTE_CADASTRADO("O paciente foi cadastrado"),
    PACIENTE_NAO_CADASTRADO("Erro ao cadastrar paciente"),
    PACIENTE_EXCLUIDO("O paciente foi excluido"),
    PACIENTE_NAO_EXCLUIDO("Erro ao excluir paciente"),

    // Médicos:
    MEDICO_NAO_ENCONTRADO("O médico solicitado não está disponível."),
    MEDICO_CADASTRADO("O médico foi cadastrado"),
    MEDICO_NAO_CADASTRADO("Erro ao cadastrar médico"),
    MEDICO_EXCLUIDO("O médico foi excluido"),
    MEDICO_NAO_EXCLUIDO("Erro ao excluir médico"),

    // Consultas:
    CONSULTA_AGENDADA("A consulta foi marcada com sucesso!"),
    CONSULTA_NAO_AGENDADA("Não foi possível marcar a consulta.");

    public String retorno;

    Verificacao(String verificacao) {
        this.retorno = verificacao;
    }

    @Override
    public String toString() {
        return this.retorno;
    }
}

package entities;

import entities.enums.Verificacao;
import jdbc.ClassConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public final class Clinica {
    // Variáveis para armazenar os médicos e pacientes sendo consultados no momento
    private Medico medicoAtual;
    private Paciente pacienteAtual;
    private ArrayList<Agenda> agenda = new ArrayList<>();

    // Getters
    public Medico getMedicoAtual() {
        return medicoAtual;
    }

    public Paciente getPacienteAtual() {
        return pacienteAtual;
    }

    // Metodo que verifica se o paciente está cadastrado no banco de dados
    public boolean verificarCadastro(String cpf, String nome, String sobrenomes) throws SQLException {
        boolean temCadastro = false;

        String sql = "select * from pacientes where cpf='" + cpf + "' and nome='" + nome + "' and sobrenomes='" + sobrenomes + "'";

        Connection conexao = ClassConnection.getConnection();
        Statement stmt = conexao.createStatement();
        ResultSet rs = stmt.executeQuery(sql); // executa a query e verifica o retorno com o result set

        if (rs.next()) { // verifica a primeira linha de retorno do ResultSet (se for true a query retornou dados)
            temCadastro = true;
            pacienteAtual = new Paciente(cpf, nome, sobrenomes);
        }

        rs.close();
        stmt.close();
        conexao.close();

        return temCadastro;
    }

    // Metodo de verificação de existencia da especialidade desejada pelo paciente no banco de dados:
    public boolean verificarEspecialidade(String especializacao) throws SQLException {
        boolean temEspecialidade = false;

        String sql = "select * from medicos where especialidade= '" + especializacao + "'";

        Connection conexao = ClassConnection.getConnection();
        Statement stmt = conexao.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        if (rs.next()) {
            temEspecialidade = true;


            String nome = rs.getString("nome");
            String sobrenome = rs.getString("sobrenome");
            Integer id = rs.getInt("id");
            String especialidade = rs.getString("especialidade");

            medicoAtual = new Medico(nome, sobrenome, id, especialidade);
        }

        rs.close();
        stmt.close();
        conexao.close();

        return temEspecialidade;
    }

    // Metodo de exibição do médico e dos horarios disponíveis:
    public String exibirHorarios() throws SQLException {
        // Apresentação do médico selecionado
        String dadosMedico =
                "Nome do(a) profissional: " + medicoAtual.getNome() +
                        "\nEspecialidade: " + medicoAtual.getEspecialidade() +
                        "\nHorários disponíveis: \n";

        // Verificação e exibição dos horários dispoíveis para este médico
        String sql = "select * from agenda where id_medico= '" + medicoAtual.getId() + "' and disponivel= 1";

        Connection conexao = ClassConnection.getConnection();
        Statement stmt = conexao.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        agenda.clear();

        while (rs.next()) {
            agenda.add(new Agenda(rs.getInt("id"), rs.getDate("datas"), rs.getTime("horarios")));
        }

        String horariosDisponiveis = "";
        Integer n= 1;

        if (agenda.isEmpty()) {
            horariosDisponiveis = "Não há horarios disponíveis para este médico";
        } else {
            for (Agenda a : agenda) {
                horariosDisponiveis += n + "- " + a.toString() + "\n";
                n++;
            }
        }

        stmt.close();
        rs.close();
        conexao.close();

        return dadosMedico + horariosDisponiveis;
    }

    // Metodo para marcar consultas e alterar a disponibilidade do medico:
    public String agendarConsulta(int indiceHorario) throws SQLException {

        Agenda horarioSelecionado = agenda.get(indiceHorario);

        Connection conexao = ClassConnection.getConnection();
        Statement stmt = conexao.createStatement();

        String sql= "update agenda set disponivel= '0' where id= '" + horarioSelecionado.getId() + "'";

        int linhasAfetadas = stmt.executeUpdate(sql);

        if (linhasAfetadas > 0) {
            return String.format(
                    "=========================================" +
                            "\n" + Verificacao.CONSULTA_AGENDADA +
                            "\nNome do profissional: " + medicoAtual.getNome() +
                            "\nEspecialidade: " + medicoAtual.getEspecialidade() +
                            "\nHorário: " + agenda.get(indiceHorario).toString()
            );
        }
        else
            return Verificacao.CONSULTA_NAO_AGENDADA.toString();
    }
}

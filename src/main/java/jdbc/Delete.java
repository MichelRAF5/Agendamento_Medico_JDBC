package jdbc;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public final class Delete {
    // Tenta deletar pacientes do banco de dados e retorna true caso consiga
    public boolean deletarPacientes(String cpf, String nome, String sobrenomes) throws SQLException {
        Connection conexao= ClassConnection.getConnection();

        String sql= "delete from pacientes where cpf='"+cpf+"' and nome='"+nome+"' and sobrenomes='"+sobrenomes+"'";

        Statement stmt= conexao.createStatement();
        int linhasAfetadas= stmt.executeUpdate(sql);

        boolean query= false;

        if (linhasAfetadas > 0) {
            query= true;
        }

        stmt.close();
        conexao.close();

        return query;
    }

    // Tenta deletar medicos do banco de dados e retorna true caso consiga
    public boolean deletarMedicos(String nome, String sobrenomes, String especialidade) throws SQLException {
        Connection conexao= ClassConnection.getConnection();

        String sql= "delete from medicos where nome='"+nome+"' and sobrenome='"+sobrenomes+"' and especialidade='"+especialidade+"'";

        Statement stmt= conexao.createStatement();
        int linhasAfetadas = stmt.executeUpdate(sql);

        boolean query= false;

        if (linhasAfetadas > 0) {
            query= true;
        }

        stmt.close();
        conexao.close();

        return query;
    }
}

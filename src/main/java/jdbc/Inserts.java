package jdbc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public final class Inserts {
    // Tenta adicionar pacientes ao banco de dados e retorna true caso consiga
    public boolean adicionarPaciente(String cpf, String nome, String sobrenomes) throws SQLException {
        Connection conexao = ClassConnection.getConnection();
        Statement stmt = conexao.createStatement();

        String sql= "insert into pacientes (cpf, nome, sobrenomes) " +
                "values " +
                "('"+cpf+"', '"+nome+"', '"+sobrenomes+ "')";


        int linhasAfetadas = stmt.executeUpdate(sql);

        boolean query= false;

        if (linhasAfetadas > 0) {
            query= true;
        }

        stmt.close();
        conexao.close();

        return query;
    }

    // Tenta adicionar medicos ao banco de dados e retorna true caso consiga
    public boolean adicionarMedicos(String nome, String sobrenomes, String especialidade) throws SQLException{
        Connection conexao= ClassConnection.getConnection();
        Statement stmt= conexao.createStatement();

        String sql= "insert into Medicos (nome, sobrenome, especialidade) " +
                "values " +
                "('"+nome+"', '"+sobrenomes+"', '"+especialidade+"')";

        int linhasAfetadas = stmt.executeUpdate(sql);

        boolean query = false;

        if (linhasAfetadas > 0) {
            query= true;
        }

        stmt.close();
        conexao.close();

        return query;
    }
}

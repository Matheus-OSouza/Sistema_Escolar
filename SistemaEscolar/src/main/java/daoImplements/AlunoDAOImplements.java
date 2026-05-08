package daoImplements;

import com.mysql.cj.protocol.Resultset;
import dao.IAlunoDAO;
import database.SQLConn;
import model.Aluno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AlunoDAOImplements implements IAlunoDAO {
    @Override
    public void salvar(Aluno aluno) {
        
    }

    @Override
    public List<Aluno> listarTodosAlunos() {
        String sql = "SELECT * FROM aluno ORDER BY nome ASC";
      List<Aluno> alunos = new ArrayList<>();

      try(Connection conn = SQLConn.getConnection()) {
          PreparedStatement stmt = conn.prepareStatement(sql);
          ResultSet rs = stmt.executeQuery();

          while (rs.next()) {
              alunos.add(new Aluno(
                      rs.getInt("idAluno"),
                      rs.getString("nome"),
                      rs.getString("cpf"),
                      rs.getString("email"),
                      rs.getDate("data_nasc").toLocalDate(),
                      rs.getString("telefone")
                      ));
          }

      } catch (SQLException e) {
          System.err.println("Erro ao listar os alunos: " + e.getMessage());
      }

      return alunos;
    }

    @Override
    public void atualizarAluno(Aluno aluno) {

    }

    @Override
    public void excluirAluno(int id) {

    }

    @Override
    public Optional<Aluno> bucarPorId(int id) {
        String sql = "SELECT * FROM aluno WHERE id = id";

        try (Connection conn = SQLConn.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Aluno aluno = new Aluno(
                        rs.getString("id"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("email"),
                        rs.getDate("data_nasc").toLocalDate(),
                        rs.getString("telefone")
                ));
                return Optional.empty();
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao buscar aluno" + ex.getMessage());
        }
    }
}

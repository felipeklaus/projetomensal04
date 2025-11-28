package br.com.projetomensal04.dao;

import br.com.projetomensal04.model.Aluno;
import br.com.projetomensal04.model.Endereco;
import br.com.projetomensal04.util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {

    public void salvar(Aluno aluno) {
        String sql = "INSERT INTO aluno (nome, cpf, rg, endereco_id, foto_base64) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getCpf());
            stmt.setString(3, aluno.getRg());

            if (aluno.getEndereco() != null && aluno.getEndereco().getId() != null) {
                stmt.setInt(4, aluno.getEndereco().getId());
            } else {
                stmt.setNull(4, Types.INTEGER);
            }

            stmt.setString(5, aluno.getFotoBase64()); // pode ser null

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao salvar aluno: " + e.getMessage());
        }
    }

    public void atualizar(Aluno aluno) {
        String sql = "UPDATE aluno SET nome = ?, cpf = ?, rg = ?, endereco_id = ?, foto_base64 = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getCpf());
            stmt.setString(3, aluno.getRg());

            if (aluno.getEndereco() != null && aluno.getEndereco().getId() != null) {
                stmt.setInt(4, aluno.getEndereco().getId());
            } else {
                stmt.setNull(4, Types.INTEGER);
            }

            stmt.setString(5, aluno.getFotoBase64());
            stmt.setInt(6, aluno.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar aluno: " + e.getMessage());
        }
    }

    public void deletar(Integer id) {
        String sql = "DELETE FROM aluno WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao deletar aluno: " + e.getMessage());
        }
    }

    public Aluno buscarPorId(Integer id) {
        String sql = "SELECT a.id, a.nome, a.cpf, a.rg, a.foto_base64, " +
                "e.id AS end_id, e.rua, e.bairro, e.cidade, e.cep " +
                "FROM aluno a " +
                "LEFT JOIN endereco e ON a.endereco_id = e.id " +
                "WHERE a.id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapAluno(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar aluno: " + e.getMessage());
        }

        return null;
    }

    public List<Aluno> listarTodos() {
        String sql = "SELECT a.id, a.nome, a.cpf, a.rg, a.foto_base64, " +
                "e.id AS end_id, e.rua, e.bairro, e.cidade, e.cep " +
                "FROM aluno a " +
                "LEFT JOIN endereco e ON a.endereco_id = e.id";

        List<Aluno> alunos = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                alunos.add(mapAluno(rs));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar alunos: " + e.getMessage());
        }

        return alunos;
    }

    // NOVO: busca por nome OU CPF
    public List<Aluno> buscarPorNomeOuCpf(String termo) {
        String sql = "SELECT a.id, a.nome, a.cpf, a.rg, a.foto_base64, " +
                "e.id AS end_id, e.rua, e.bairro, e.cidade, e.cep " +
                "FROM aluno a " +
                "LEFT JOIN endereco e ON a.endereco_id = e.id " +
                "WHERE a.nome LIKE ? OR a.cpf LIKE ?";

        List<Aluno> alunos = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String like = "%" + termo + "%";
            stmt.setString(1, like);
            stmt.setString(2, like);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    alunos.add(mapAluno(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar alunos por filtro: " + e.getMessage());
        }

        return alunos;
    }

    private Aluno mapAluno(ResultSet rs) throws SQLException {
        Endereco end = null;
        int endId = rs.getInt("end_id");
        if (!rs.wasNull()) {
            end = new Endereco(
                    endId,
                    rs.getString("rua"),
                    rs.getString("bairro"),
                    rs.getString("cidade"),
                    rs.getString("cep")
            );
        }

        Aluno aluno = new Aluno();
        aluno.setId(rs.getInt("id"));
        aluno.setNome(rs.getString("nome"));
        aluno.setCpf(rs.getString("cpf"));
        aluno.setRg(rs.getString("rg"));
        aluno.setEndereco(end);
        aluno.setFotoBase64(rs.getString("foto_base64"));

        return aluno;
    }
}

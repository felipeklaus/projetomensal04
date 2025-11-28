package br.com.projetomensal04.dao;

import br.com.projetomensal04.model.Endereco;
import br.com.projetomensal04.util.ConnectionFactory;

import java.sql.*;

public class EnderecoDAO {

    public Integer salvar(Endereco endereco) {
        String sql = "INSERT INTO endereco (rua, bairro, cidade, cep) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, endereco.getRua());
            stmt.setString(2, endereco.getBairro());
            stmt.setString(3, endereco.getCidade());
            stmt.setString(4, endereco.getCep());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    endereco.setId(id);
                    return id;
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao salvar endereço: " + e.getMessage());
        }
        return null;
    }

    public Endereco buscarPorId(Integer id) {
        String sql = "SELECT * FROM endereco WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Endereco end = new Endereco();
                    end.setId(rs.getInt("id"));
                    end.setRua(rs.getString("rua"));
                    end.setBairro(rs.getString("bairro"));
                    end.setCidade(rs.getString("cidade"));
                    end.setCep(rs.getString("cep"));
                    return end;
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar endereço: " + e.getMessage());
        }

        return null;
    }
}

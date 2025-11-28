package br.com.projetomensal04.dao;

import br.com.projetomensal04.model.Usuario;
import br.com.projetomensal04.util.ConnectionFactory;

import java.sql.*;

public class UsuarioDAO {

    public Usuario autenticar(String nome, String senha) {
        String sql = "SELECT * FROM usuario WHERE nome = ? AND senha = ? AND status = 'ATIVO'";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, senha);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Usuario user = new Usuario();
                    user.setId(rs.getInt("id"));
                    user.setNome(rs.getString("nome"));
                    user.setSenha(rs.getString("senha"));
                    user.setStatus(rs.getString("status"));
                    return user;
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao autenticar usuário: " + e.getMessage());
        }

        return null;
    }

    public boolean existePorNome(String nome) {
        String sql = "SELECT 1 FROM usuario WHERE nome = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.out.println("Erro ao verificar usuário: " + e.getMessage());
            return false;
        }
    }

    public boolean salvar(Usuario usuario) {
        String sql = "INSERT INTO usuario (nome, senha, status) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getSenha());
            stmt.setString(3, usuario.getStatus());

            int linhas = stmt.executeUpdate();
            return linhas > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao salvar usuário: " + e.getMessage());
            return false;
        }
    }
}

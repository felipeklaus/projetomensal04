package br.com.projetomensal04.view;

import br.com.projetomensal04.dao.UsuarioDAO;
import br.com.projetomensal04.model.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtSenha;
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public LoginFrame() {
        setTitle("Sistema projetomensal04 - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 280);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblTitulo = new JLabel("Sistema de Cadastro de Alunos", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setBorder(new EmptyBorder(0, 0, 10, 0));
        painelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        JPanel painelForm = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblUsuario = new JLabel("Usuário:");
        JLabel lblSenha = new JLabel("Senha:");

        txtUsuario = new JTextField();
        txtSenha = new JPasswordField();

        gbc.gridx = 0;
        gbc.gridy = 0;
        painelForm.add(lblUsuario, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1;
        painelForm.add(txtUsuario, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        painelForm.add(lblSenha, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1;
        painelForm.add(txtSenha, gbc);

        painelPrincipal.add(painelForm, BorderLayout.CENTER);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setPreferredSize(new Dimension(110, 30));
        btnEntrar.addActionListener(e -> fazerLogin());

        JButton btnCadastrar = new JButton("Cadastrar usuário");
        btnCadastrar.setPreferredSize(new Dimension(160, 30));
        btnCadastrar.addActionListener(e -> abrirCadastroUsuario());

        JPanel painelBotoes = new JPanel();
        painelBotoes.setBorder(new EmptyBorder(15, 0, 0, 0));
        painelBotoes.add(btnEntrar);
        painelBotoes.add(btnCadastrar);

        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        setContentPane(painelPrincipal);
    }

    private void fazerLogin() {
        String usuario = txtUsuario.getText().trim();
        String senha = new String(txtSenha.getPassword());

        if (usuario.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha usuário e senha.");
            return;
        }

        Usuario user = usuarioDAO.autenticar(usuario, senha);

        if (user != null) {
            new MenuPrincipalFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Usuário ou senha inválidos.");
        }
    }

    private void abrirCadastroUsuario() {
        new UsuarioCadastroFrame().setVisible(true);
    }
}

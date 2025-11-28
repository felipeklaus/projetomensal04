package br.com.projetomensal04.view;

import br.com.projetomensal04.dao.UsuarioDAO;
import br.com.projetomensal04.model.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class UsuarioCadastroFrame extends JFrame {

    private JTextField txtNome;
    private JPasswordField txtSenha;
    private JPasswordField txtConfirmaSenha;
    private JComboBox<String> comboStatus;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public UsuarioCadastroFrame() {
        setTitle("Cadastro de Usuário");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblTitulo = new JLabel("Novo Usuário", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setBorder(new EmptyBorder(0, 0, 15, 0));
        painelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        txtNome = new JTextField();
        txtSenha = new JPasswordField();
        txtConfirmaSenha = new JPasswordField();
        comboStatus = new JComboBox<>(new String[]{"ATIVO", "INATIVO"});
        comboStatus.setSelectedItem("ATIVO");

        int linha = 0;

        gbc.gridx = 0; gbc.gridy = linha; gbc.gridwidth = 1; gbc.weightx = 0;
        form.add(new JLabel("Nome de usuário:"), gbc);
        gbc.gridx = 1; gbc.gridy = linha; gbc.gridwidth = 2; gbc.weightx = 1;
        form.add(txtNome, gbc);
        linha++;

        gbc.gridx = 0; gbc.gridy = linha; gbc.gridwidth = 1; gbc.weightx = 0;
        form.add(new JLabel("Senha:"), gbc);
        gbc.gridx = 1; gbc.gridy = linha; gbc.gridwidth = 2; gbc.weightx = 1;
        form.add(txtSenha, gbc);
        linha++;

        gbc.gridx = 0; gbc.gridy = linha; gbc.gridwidth = 1; gbc.weightx = 0;
        form.add(new JLabel("Confirmar senha:"), gbc);
        gbc.gridx = 1; gbc.gridy = linha; gbc.gridwidth = 2; gbc.weightx = 1;
        form.add(txtConfirmaSenha, gbc);
        linha++;

        gbc.gridx = 0; gbc.gridy = linha; gbc.gridwidth = 1; gbc.weightx = 0;
        form.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1; gbc.gridy = linha; gbc.gridwidth = 2; gbc.weightx = 1;
        form.add(comboStatus, gbc);
        linha++;

        painelPrincipal.add(form, BorderLayout.CENTER);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setPreferredSize(new Dimension(100, 30));
        btnSalvar.addActionListener(e -> salvar());

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setPreferredSize(new Dimension(100, 30));
        btnCancelar.addActionListener(e -> dispose());

        JPanel painelBotoes = new JPanel();
        painelBotoes.setBorder(new EmptyBorder(15, 0, 0, 0));
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnCancelar);

        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        setContentPane(painelPrincipal);
    }

    private void salvar() {
        String nome = txtNome.getText().trim();
        String senha = new String(txtSenha.getPassword());
        String confirma = new String(txtConfirmaSenha.getPassword());
        String status = (String) comboStatus.getSelectedItem();

        if (nome.isEmpty() || senha.isEmpty() || confirma.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
            return;
        }

        if (!senha.equals(confirma)) {
            JOptionPane.showMessageDialog(this, "As senhas não conferem.");
            return;
        }

        if (usuarioDAO.existePorNome(nome)) {
            JOptionPane.showMessageDialog(this, "Já existe usuário com esse nome.");
            return;
        }

        Usuario u = new Usuario();
        u.setNome(nome);
        u.setSenha(senha);
        u.setStatus(status);

        boolean ok = usuarioDAO.salvar(u);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar usuário.");
        }
    }
}

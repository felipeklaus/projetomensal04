package br.com.projetomensal04.view;

import br.com.projetomensal04.dao.AlunoDAO;
import br.com.projetomensal04.dao.EnderecoDAO;
import br.com.projetomensal04.model.Aluno;
import br.com.projetomensal04.model.Endereco;
import br.com.projetomensal04.service.ViaCepService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.nio.file.Files;
import java.util.Base64;

public class AlunoCadastroFrame extends JFrame {

    private JTextField txtNome, txtCpf, txtRg;
    private JTextField txtCep, txtRua, txtBairro, txtCidade;

    private final AlunoDAO alunoDAO = new AlunoDAO();
    private final EnderecoDAO enderecoDAO = new EnderecoDAO();

    // NOVO: foto em Base64
    private String fotoBase64;

    public AlunoCadastroFrame() {
        setTitle("Cadastro de Aluno");
        setSize(550, 480);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblTitulo = new JLabel("Cadastro de Aluno", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setBorder(new EmptyBorder(0, 0, 15, 0));
        painelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        txtNome = new JTextField();
        txtCpf = new JTextField();
        txtRg = new JTextField();
        txtCep = new JTextField();
        txtRua = new JTextField();
        txtBairro = new JTextField();
        txtCidade = new JTextField();

        JButton btnBuscarCep = new JButton("Buscar CEP (ViaCEP)");
        btnBuscarCep.addActionListener(e -> buscarCep());

        JButton btnCarregarFoto = new JButton("Carregar Foto");
        btnCarregarFoto.addActionListener(e -> carregarFoto());

        int linha = 0;

        gbc.gridx = 0; gbc.gridy = linha; gbc.gridwidth = 1; gbc.weightx = 0;
        form.add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1; gbc.gridy = linha; gbc.gridwidth = 3; gbc.weightx = 1;
        form.add(txtNome, gbc);
        linha++;

        gbc.gridx = 0; gbc.gridy = linha; gbc.gridwidth = 1; gbc.weightx = 0;
        form.add(new JLabel("CPF:"), gbc);
        gbc.gridx = 1; gbc.gridy = linha; gbc.gridwidth = 3; gbc.weightx = 1;
        form.add(txtCpf, gbc);
        linha++;

        gbc.gridx = 0; gbc.gridy = linha; gbc.gridwidth = 1; gbc.weightx = 0;
        form.add(new JLabel("RG:"), gbc);
        gbc.gridx = 1; gbc.gridy = linha; gbc.gridwidth = 3; gbc.weightx = 1;
        form.add(txtRg, gbc);
        linha++;

        // CEP + botão ViaCEP
        gbc.gridx = 0; gbc.gridy = linha; gbc.gridwidth = 1; gbc.weightx = 0;
        form.add(new JLabel("CEP:"), gbc);
        gbc.gridx = 1; gbc.gridy = linha; gbc.gridwidth = 2; gbc.weightx = 1;
        form.add(txtCep, gbc);
        gbc.gridx = 3; gbc.gridy = linha; gbc.gridwidth = 1; gbc.weightx = 0;
        form.add(btnBuscarCep, gbc);
        linha++;

        gbc.gridx = 0; gbc.gridy = linha; gbc.gridwidth = 1; gbc.weightx = 0;
        form.add(new JLabel("Rua:"), gbc);
        gbc.gridx = 1; gbc.gridy = linha; gbc.gridwidth = 3; gbc.weightx = 1;
        form.add(txtRua, gbc);
        linha++;

        gbc.gridx = 0; gbc.gridy = linha; gbc.gridwidth = 1; gbc.weightx = 0;
        form.add(new JLabel("Bairro:"), gbc);
        gbc.gridx = 1; gbc.gridy = linha; gbc.gridwidth = 3; gbc.weightx = 1;
        form.add(txtBairro, gbc);
        linha++;

        gbc.gridx = 0; gbc.gridy = linha; gbc.gridwidth = 1; gbc.weightx = 0;
        form.add(new JLabel("Cidade:"), gbc);
        gbc.gridx = 1; gbc.gridy = linha; gbc.gridwidth = 3; gbc.weightx = 1;
        form.add(txtCidade, gbc);
        linha++;

        // NOVO: botão para carregar foto
        gbc.gridx = 0; gbc.gridy = linha; gbc.gridwidth = 4; gbc.weightx = 1;
        form.add(btnCarregarFoto, gbc);
        linha++;

        painelPrincipal.add(form, BorderLayout.CENTER);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setPreferredSize(new Dimension(100, 30));
        btnSalvar.addActionListener(e -> salvar());

        JButton btnCancelar = new JButton("Fechar");
        btnCancelar.setPreferredSize(new Dimension(100, 30));
        btnCancelar.addActionListener(e -> dispose());

        JPanel painelBotoes = new JPanel();
        painelBotoes.setBorder(new EmptyBorder(15, 0, 0, 0));
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnCancelar);

        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        setContentPane(painelPrincipal);
    }

    private void buscarCep() {
        String cep = txtCep.getText().trim();
        if (cep.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o CEP.");
            return;
        }

        Endereco end = ViaCepService.buscarPorCep(cep);
        if (end == null) {
            JOptionPane.showMessageDialog(this, "CEP não encontrado.");
        } else {
            txtRua.setText(end.getRua());
            txtBairro.setText(end.getBairro());
            txtCidade.setText(end.getCidade());
        }
    }

    private void carregarFoto() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                File file = chooser.getSelectedFile();
                byte[] bytes = Files.readAllBytes(file.toPath());
                fotoBase64 = Base64.getEncoder().encodeToString(bytes);
                JOptionPane.showMessageDialog(this, "Foto carregada com sucesso.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao carregar foto: " + ex.getMessage());
            }
        }
    }

    private void salvar() {
        String nome = txtNome.getText().trim();
        String cpf = txtCpf.getText().trim();
        String rg = txtRg.getText().trim();

        if (nome.isEmpty() || cpf.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nome e CPF são obrigatórios.");
            return;
        }

        Endereco end = new Endereco();
        end.setRua(txtRua.getText().trim());
        end.setBairro(txtBairro.getText().trim());
        end.setCidade(txtCidade.getText().trim());
        end.setCep(txtCep.getText().trim());

        Integer idEnd = enderecoDAO.salvar(end);
        end.setId(idEnd);

        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setCpf(cpf);
        aluno.setRg(rg);
        aluno.setEndereco(end);
        aluno.setFotoBase64(fotoBase64); // pode ser null se não carregou

        alunoDAO.salvar(aluno);

        JOptionPane.showMessageDialog(this, "Aluno cadastrado com sucesso!");
        dispose();
    }
}

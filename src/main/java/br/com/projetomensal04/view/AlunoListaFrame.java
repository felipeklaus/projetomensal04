package br.com.projetomensal04.view;

import br.com.projetomensal04.dao.AlunoDAO;
import br.com.projetomensal04.model.Aluno;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AlunoListaFrame extends JFrame {

    private final AlunoDAO alunoDAO = new AlunoDAO();
    private JTable tabela;
    private DefaultTableModel modelo;
    private JTextField txtBusca;

    public AlunoListaFrame() {
        setTitle("Lista de Alunos");
        setSize(850, 450);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBorder(new EmptyBorder(10, 10, 10, 10));

        // topo: título + campo de busca
        JPanel painelTopo = new JPanel(new BorderLayout());
        JLabel lblTitulo = new JLabel("Alunos Cadastrados", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setBorder(new EmptyBorder(0, 0, 10, 0));
        painelTopo.add(lblTitulo, BorderLayout.NORTH);

        JPanel painelBusca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelBusca.add(new JLabel("Buscar (nome ou CPF):"));
        txtBusca = new JTextField(25);
        painelBusca.add(txtBusca);
        painelTopo.add(painelBusca, BorderLayout.SOUTH);

        painelPrincipal.add(painelTopo, BorderLayout.NORTH);

        modelo = new DefaultTableModel(
                new Object[]{"ID", "Nome", "CPF", "RG", "Endereço"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabela = new JTable(modelo);
        tabela.setRowHeight(22);
        tabela.getTableHeader().setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(tabela);
        painelPrincipal.add(scroll, BorderLayout.CENTER);

        JButton btnAtualizar = new JButton("Editar selecionado");
        JButton btnExcluir = new JButton("Excluir selecionado");
        JButton btnFechar = new JButton("Fechar");

        btnAtualizar.addActionListener(e -> atualizarSelecionado());
        btnExcluir.addActionListener(e -> excluirSelecionado());
        btnFechar.addActionListener(e -> dispose());

        JPanel painelBotoes = new JPanel();
        painelBotoes.setBorder(new EmptyBorder(10, 0, 0, 0));
        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnFechar);

        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        setContentPane(painelPrincipal);

        // carga inicial
        carregarDados();

        // 🔥 BUSCA EM TEMPO REAL: toda alteração no texto chama buscar()
        txtBusca.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                buscar();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                buscar();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                buscar();
            }
        });
    }

    private void preencherTabela(List<Aluno> alunos) {
        modelo.setRowCount(0);
        for (Aluno a : alunos) {
            modelo.addRow(new Object[]{
                    a.getId(),
                    a.getNome(),
                    a.getCpf(),
                    a.getRg(),
                    a.getEndereco() != null ? a.getEndereco().toString() : ""
            });
        }
    }

    private void carregarDados() {
        preencherTabela(alunoDAO.listarTodos());
    }

    private void buscar() {
        String termo = txtBusca.getText().trim();
        if (termo.isEmpty()) {
            carregarDados();
        } else {
            preencherTabela(alunoDAO.buscarPorNomeOuCpf(termo));
        }
    }

    private void atualizarSelecionado() {
        int row = tabela.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um aluno.");
            return;
        }

        Integer id = (Integer) tabela.getValueAt(row, 0);
        new AlunoCadastroEdicaoFrame(id, this).setVisible(true);
    }

    private void excluirSelecionado() {
        int row = tabela.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um aluno.");
            return;
        }

        Integer id = (Integer) tabela.getValueAt(row, 0);
        int resp = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir este aluno?",
                "Confirmação",
                JOptionPane.YES_NO_OPTION
        );

        if (resp == JOptionPane.YES_OPTION) {
            alunoDAO.deletar(id);
            carregarDados();
        }
    }

    public void recarregar() {
        carregarDados();
    }
}

package br.com.projetomensal04.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MenuPrincipalFrame extends JFrame {

    public MenuPrincipalFrame() {
        setTitle("Sistema projetomensal04 - Menu Principal");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblTitulo = new JLabel("Menu Principal", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setBorder(new EmptyBorder(0, 0, 20, 0));
        painelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        JPanel painelCentro = new JPanel(new GridLayout(2, 1, 10, 10));

        JButton btnCadastrarAluno = new JButton("Cadastrar Aluno");
        JButton btnListarAlunos = new JButton("Listar / Editar / Remover Alunos");

        btnCadastrarAluno.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btnListarAlunos.setFont(new Font("SansSerif", Font.PLAIN, 14));

        btnCadastrarAluno.addActionListener(e -> new AlunoCadastroFrame().setVisible(true));
        btnListarAlunos.addActionListener(e -> new AlunoListaFrame().setVisible(true));

        painelCentro.add(btnCadastrarAluno);
        painelCentro.add(btnListarAlunos);

        JPanel wrapperCentro = new JPanel(new GridBagLayout());
        wrapperCentro.add(painelCentro);

        painelPrincipal.add(wrapperCentro, BorderLayout.CENTER);

        setContentPane(painelPrincipal);
    }
}

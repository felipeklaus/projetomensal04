package br.com.projetomensal04;

import br.com.projetomensal04.view.LoginFrame;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // ignore
        }

        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}

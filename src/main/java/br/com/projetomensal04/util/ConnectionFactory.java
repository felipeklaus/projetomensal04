package br.com.projetomensal04.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String URL = "jdbc:mysql://localhost:3306/projetomensal04";
    private static final String USER = "root";          // ajuste para o seu MySQL
    private static final String PASSWORD = "1234";          // ajuste para o seu MySQL

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("Erro ao conectar no banco: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}

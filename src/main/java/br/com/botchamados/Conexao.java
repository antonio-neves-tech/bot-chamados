package br.com.botchamados;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    public static Connection conectar() throws SQLException {
    
        String url = "jdbc:mariadb://localhost:3306/bot_chamados";
        String usuario = "bot_app";
        String senha = System.getenv("BOT_DB_PASSWORD");

        return DriverManager.getConnection(url, usuario, senha);
    }
}
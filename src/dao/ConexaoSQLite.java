package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoSQLite {
    private static final String URL = "jdbc:sqlite:academia.db";

    public static Connection conectar() throws SQLException {
        Connection conexao = DriverManager.getConnection(URL);
        inicializarTabela(conexao);
        return conexao;
    }

    private static void inicializarTabela(Connection conexao) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS alunos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nome TEXT NOT NULL, "
                + "idade INTEGER NOT NULL, "
                + "peso REAL NOT NULL, "
                + "altura REAL NOT NULL, "
                + "objetivo TEXT NOT NULL"
                + ");";

        try (Statement stmt = conexao.createStatement()) {
            stmt.execute(sql);
        }
    }
}
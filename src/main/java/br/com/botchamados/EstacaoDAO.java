package br.com.botchamados;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import br.com.botchamados.model.Estacao;

import java.util.ArrayList;
import java.util.List;

public class EstacaoDAO {

    public List<Estacao> listarTodas() throws SQLException { // Método para listar todas as estações do banco de dados

        List<Estacao> estacoes = new ArrayList<>();

        String sql = "SELECT id,nome FROM estacoes";

        try (Connection conexao = Conexao.conectar(); 
             PreparedStatement stmt = conexao.prepareStatement(sql); // Preparando a consulta SQL
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                int id = resultado.getInt("id");
                String nome = resultado.getString("nome");

                Estacao estacao = new Estacao(id, nome);

                estacoes.add(estacao);
            }
        }

        return estacoes;
    }
}

package br.com.botchamados;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import br.com.botchamados.model.ATM;
import br.com.botchamados.model.Estacao;
import br.com.botchamados.model.ModeloATM;

import java.util.ArrayList;
import java.util.List;





public class AtmsDAO {
    
    public List<ATM> listarTodas() throws SQLException{

         List<ATM> atms = new ArrayList<>();
         

        String sql = "SELECT\n" + //
                        "    e.id AS estacao_id,\n" + //
                        "    a.id AS atm_id,\n" + //
                        "    m.id AS modelo_id,\n" + //
                        "    a.numero,\n" + //
                        "    m.nome AS modelo,\n" + //
                        "    e.nome AS nome_estacao\n" + //
                        "FROM atms AS a\n" + //
                        "INNER JOIN modelos_atms AS m\n" + //
                        "    ON a.modelo_id = m.id\n" + //
                        "INNER JOIN estacoes AS e\n" + //
                        "    ON a.estacao_id = e.id;";
        try (Connection conexao = Conexao.conectar(); 
             PreparedStatement stmt = conexao.prepareStatement(sql); // Preparando a consulta SQL
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                int estacaoId = resultado.getInt("estacao_id");
                int atmId = resultado.getInt("atm_id");
                int modeloId = resultado.getInt("modelo_id");

                String numero = resultado.getString("numero");
                String nomeEstacao = resultado.getString("nome_estacao");
                String modelo = resultado.getString("modelo");

                Estacao estacao = new Estacao(estacaoId, nomeEstacao);
                ModeloATM modeloATM = new ModeloATM(modeloId, modelo);

                ATM atm = new ATM(atmId, numero, estacao, modeloATM);

            atms.add(atm);
            }
        }
        return atms;
    }

}

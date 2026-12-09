package br.com.botchamados;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import br.com.botchamados.model.Problema;
import br.com.botchamados.ProblemasDAO;


import java.util.ArrayList;
import java.util.List;

public class ProblemasDAO {
    
    public List<Problema> listarTodos() throws SQLException{

         List<Problema> problemas = new ArrayList<>();
         

        String sql = " SELECT problemas.id,modelos_atms.id AS modelo_id, problemas.descricao,problemas.categoria, problemas.tratativa, problemas.escalonado FROM modelo_problema INNER JOIN problemas ON modelo_problema.problema_id = problemas.id INNER JOIN modelos_atms ON modelo_problema.modelo_id = modelos_atms.id;";
        try (Connection conexao = Conexao.conectar(); 
             PreparedStatement stmt = conexao.prepareStatement(sql); // Preparando a consulta SQL
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {
                int id = resultado.getInt("problemas.id");
                int Modeloid = resultado.getInt("modelo_id");
                String descricao = resultado.getString("descricao");
                String categoria = resultado.getString("categoria");
                String tratativa = resultado.getString("tratativa");
                boolean escalonado = resultado.getBoolean("escalonado");
                

                Problema problema = new Problema(id,Modeloid, categoria, descricao, tratativa, escalonado); // 0 as a placeholder for the id
                
                problemas.add(problema);
            }
        }
        return problemas;
    }
}

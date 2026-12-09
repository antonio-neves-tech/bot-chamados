package br.com.botchamados;


import java.sql.SQLException;

import java.util.List;
import br.com.botchamados.model.ATM;
import br.com.botchamados.model.Estacao;
import br.com.botchamados.model.Problema;


public class TesteConexao {

    public static void main(String[] args) {

        try {
            EstacaoDAO estacaoDAO = new EstacaoDAO();
            List<Estacao> estacoes = estacaoDAO.listarTodas();
        

            System.out.println("Estações cadastradas:");
            for (Estacao estacao : estacoes) {
                System.out.println("ID: " + estacao.getId() + ", Nome: " + estacao.getNome());
            }
            
        
        } catch (SQLException e) {
            System.err.println("Erro ao listar estações: " + e.getMessage());
        }

        try{AtmsDAO atmDAO = new AtmsDAO();
            List<ATM> atms = atmDAO.listarTodas();
            System.out.println("ATMs cadastradas:");
            for (ATM atm : atms) {
                System.out.println("ID: " + atm.getId() + ", Número: " + atm.getNumero() + ", Estação: " + atm.getEstacao().getNome());
            }}
            catch (SQLException e) {
            System.err.println("Erro ao listar ATMs: " + e.getMessage());}

        try {
            ProblemasDAO problemasDAO = new ProblemasDAO();
            List<Problema> problemas = problemasDAO.listarTodos();
        
            System.out.println("Problemas cadastrados:");
            for (Problema problema : problemas) {
                System.out.println("ID: " + problema.getId() + ", Categoria: " + problema.getCategoria() + ", Descrição: " + problema.getDescricao());
            }}
          catch (SQLException e) {
            System.err.println("Erro ao listar problemas: " + e.getMessage());
    }

    
       
}
}

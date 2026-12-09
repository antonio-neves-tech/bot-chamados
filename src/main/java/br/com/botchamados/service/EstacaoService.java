package br.com.botchamados.service;


import br.com.botchamados.model.Estacao;

public class EstacaoService {

     public boolean verificarEstacao (Estacao estacao){
             
            return estacao.getATMs().isEmpty();
        }
    
}
package br.com.botchamados.service;

import java.time.LocalDateTime;

import br.com.botchamados.model.ATM;
import br.com.botchamados.model.Chamado;
import br.com.botchamados.model.Problema;

public class ChamadoService {

    public Chamado criarChamado(ATM atmEscolhida, Problema problemaEscolhido, LocalDateTime inicioConversa){

             Chamado chamado = new Chamado(
     
        atmEscolhida,
        problemaEscolhido,
        inicioConversa,
        problemaEscolhido.getTratativaPadrao());
         
        

        return chamado;
        }

        public LocalDateTime obterDataHoraAtual() {
         // 1. Cria a variável e guarda o valor
         LocalDateTime inicioConversa = LocalDateTime.now();
    
        // 2. Retorna a variável diretamente
        return inicioConversa; 
}

    
}

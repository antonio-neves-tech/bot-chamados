package br.com.botchamados.model;

import java.time.LocalDateTime;



public class Chamado {
    
    private ATM atm;
    private Problema problema;
    private LocalDateTime horarioInicial;
    private LocalDateTime horarioFinal;
    private String descricao;
    private String categoria;
    private final String autorizadoPor = "SSO";
    private String tratativa;
    
   

    public Chamado(ATM atm, Problema problema,LocalDateTime inicioConversa,String descricao) { // constructor
        
        this.atm = atm;
        this.problema = problema;
        this.horarioInicial = inicioConversa.minusMinutes(5);
        this.horarioFinal = inicioConversa.plusMinutes(8);
        this.categoria = problema.getCategoria();
        this.descricao = descricao;
        this.tratativa = problema.getTratativaPadrao();
        
       
    }

   

    public ATM getAtm() {
        return atm;
    }

    public Problema getProblema() {
        return problema;
    }

    public LocalDateTime getHorarioInicial() {
        return horarioInicial;
    }

    public LocalDateTime getHorarioFinal() {
        return horarioFinal;
    }
 
    public String getCategoria() {
        return categoria;
    }

    public String getDescricao() {
        return descricao;
    }
    
    public String getTratativa() {
        return tratativa;
    } 

 
   
    public Boolean isEqOperacional() {
        return !problema.isEscalonado();
    }
   

    public String getAutorizadoPor() {
        return autorizadoPor;
    }
    

    
}

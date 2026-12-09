package br.com.botchamados.model;

import java.util.List;
import java.util.ArrayList;



public class ModeloATM {
     
    private int id;
    private String nome;
    private List<Problema> problemas = new ArrayList<>(); // list to store problems associated with the ATM model
    


public void adicionarProblema(Problema problema) { // method to add a problem to the list
        problemas.add(problema);
        
        
    }

    public List<Problema> getProblemas() { // method to get the list of problems
        return problemas;
    }

    
    
    

    public ModeloATM(int id, String nome) {
        this.id = id;
        this.nome = nome;
        
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
    

    
}
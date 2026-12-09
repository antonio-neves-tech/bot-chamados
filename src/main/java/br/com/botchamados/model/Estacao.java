package br.com.botchamados.model;

import java.util.ArrayList;
import java.util.List;

public class Estacao{
    
    private int id;
    private String nome;
    private List<ATM> atms = new ArrayList<>();

    public Estacao (int id, String nome) {
        this.id = id;
        this.nome = nome;

    }

    public void adicionarATM(ATM atm) {
        atms.add(atm);
    }

    public List<ATM> getATMs() { // method to get the list of ATMs
        return atms;
    }



    public int getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

}
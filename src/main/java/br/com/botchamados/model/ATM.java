package br.com.botchamados.model;

public class ATM {
    
    private int id;
    private String numero;
    private Estacao estacao;
    private ModeloATM modelo;


    public ATM (int id, String numero, Estacao estacao, ModeloATM modelo) {
        this.id = id;
        this.numero = numero;
        this.estacao = estacao;
        this.modelo = modelo;
    }

    public int getId(){
        return id;
    }

    public String getNumero(){
        return numero;
    }

    public Estacao getEstacao(){
        return estacao;
    }
    public ModeloATM getModelo(){
        return modelo;
    }
    
}

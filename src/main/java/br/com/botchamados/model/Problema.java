package br.com.botchamados.model;

public class Problema {
    private int id;
    private int Modeloid;
    private String descricao;
    private String categoria;
  // private String modeloProblema;
    private Boolean escalonado;
    private String tratativaPadrao;
    

    public Problema( int id,int Modeloid, String categoria, String descricao,  String tratativa, Boolean escalonado) { // constructor
        
        this.id = id;
        this.Modeloid = Modeloid;
        this.categoria = categoria;
        this.descricao = descricao;
        this.tratativaPadrao= tratativa;
        this.escalonado = escalonado;
        
        
    }

    public int getId() {
       return id;
  }
 
    public String getCategoria() {
        return categoria;
    }

    public String getDescricao() {
        return descricao;
    }
    
    public String getTratativaPadrao() {
        return tratativaPadrao;
    } 
   

    public Boolean isEscalonado() {
        return escalonado;
    }
    public int getModeloid() {
        return Modeloid;
    }

 //   public String getModeloProblema() {
   //  return modeloProblema;
  //  }

   
      

}

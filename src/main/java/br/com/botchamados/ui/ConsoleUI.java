package br.com.botchamados.ui;


import br.com.botchamados.model.ATM;
import br.com.botchamados.model.Chamado;
import br.com.botchamados.model.Estacao;
import br.com.botchamados.model.Problema;
import br.com.botchamados.service.FormatadorChamado;



import java.util.List;
import java.util.Scanner;

public class ConsoleUI {

    public void apresentarEstacoes(List<Estacao> estacoes){
            
                System.out.println("Selecione uma estação:");

                for (int i = 0; i < estacoes.size(); i++) {
            System.out.println(
                (i + 1) + " - " + estacoes.get(i).getNome()
    );
}
        }

        public  void apresentarATMs(Estacao estacaoEscolhida){

            
           if (estacaoEscolhida != null) {
    
    System.out.println(
        "ATMs da estação: " + estacaoEscolhida.getNome()
    ); List<ATM> atmsDisponiveis = estacaoEscolhida.getATMs();
   

    for (int i = 0; i < atmsDisponiveis.size(); i++) {
        System.out.println(
            (i + 1) + " - " + atmsDisponiveis.get(i).getNumero()
        );
        }
        
    }
}

//Seleções

    public Estacao selecionarEstacao( List<Estacao> estacoes,Scanner scanner) {
            boolean estacaoValida = false;
            int opcaoEstacao = 0;
            Estacao estacaoEscolhida = null;
            

             while(!estacaoValida){

System.out.print("Digite o número da estação: ");

 
if(scanner.hasNextInt()){
        opcaoEstacao = scanner.nextInt();
    
    
if( opcaoEstacao >= 1 && opcaoEstacao <= estacoes.size()){
    estacaoValida = true; //Finaliza o while

     estacaoEscolhida = estacoes.get(opcaoEstacao - 1);

    System.out.println(
        "Estação selecionada: " + estacaoEscolhida.getNome()
    );
}
     else{
        System.out.println("Estação Inválida, tente novamente");
        
    }
    
   
}  
else{
        System.out.println("Digite Apenas números inteiros, tente novamente:");
        scanner.next();
     }
        }
        return estacaoEscolhida;
    }

    public ATM selecionarATM(Estacao estacaoEscolhida, Scanner scanner){
            
       
             List<ATM> atmsDisponiveis = estacaoEscolhida.getATMs();

            int opcaoATM = 0;
            boolean atmValida = false;
            ATM atmEscolhida= null;

            
 
    while(!atmValida){

        System.out.println("Selecione a ATM: ");
        if(scanner.hasNextInt()){
           opcaoATM = scanner.nextInt();
        
        if(opcaoATM >= 1 && opcaoATM <= estacaoEscolhida.getATMs().size()){
        atmValida = true;
        atmEscolhida = atmsDisponiveis.get(opcaoATM - 1);

    System.out.println(
        "ATM selecionada: " + atmEscolhida.getNumero()
    );}
    else{
        System.out.println("Selecione uma opção dentro das possibilidades");
         
    }
}
else{
    System.out.println("São aceitos apenas números inteiros");
    scanner.next();
}
    }
  System.out.println(
        "Modelo da ATM: " + atmEscolhida.getModelo().getNome()
    ); 
    return atmEscolhida;
        }

         public void apresentarProblemas(ATM atmEscolhida) throws Exception{
       
           
        List<Problema> problemasDisponiveis =
       atmEscolhida.getModelo().getProblemas();
     

       System.out.println("Problemas disponíveis para a ATM " + atmEscolhida.getNumero());

       for (int i = 0; i < problemasDisponiveis.size(); i++) {
            System.out.println((i + 1) + " - " + problemasDisponiveis.get(i).getDescricao());
            }
    }

    public Problema selecionarProblema(ATM atmEscolhida, Scanner scanner){
          
             boolean problemaValido = false;
            int opcaoProblema = 0;
            Problema problemaEscolhido = null;
        
            List<Problema> problemasDisponiveis = atmEscolhida.getModelo().getProblemas();
        
       while(!problemaValido){
        System.out.println("Selecione um problema: ");

        if(scanner.hasNextInt()){
            opcaoProblema = scanner.nextInt();
        }
        else{
            System.out.println("Opção inválida, digite um número inteiro");
            scanner.next(); 
            continue;
        }
        if(opcaoProblema >= 1 && opcaoProblema <= problemasDisponiveis.size()){
            problemaValido = true;
            problemaEscolhido = problemasDisponiveis.get(opcaoProblema - 1);
            

        
        }
        else {
    System.out.println("Opção de problema inválida! Selecione uma das apresentadas");
    
}
    }
    return problemaEscolhido;
}

    public void apresentarCabecalho(Chamado chamado){

    FormatadorChamado formatador = new FormatadorChamado();
    System.out.println();
    System.out.println("CHAMADO GERADO:");
    System.out.println(formatador.formatar(chamado));
            

}
}  


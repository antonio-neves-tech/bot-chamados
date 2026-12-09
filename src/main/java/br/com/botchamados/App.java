package br.com.botchamados;

    import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
   
    import br.com.botchamados.telegram.BotTelegram;
    import br.com.botchamados.model.Estacao;
    import br.com.botchamados.model.ATM;
    import br.com.botchamados.model.Problema;
    import br.com.botchamados.model.Chamado;
    import br.com.botchamados.service.EstacaoService;
    import br.com.botchamados.ui.ConsoleUI;
    import br.com.botchamados.service.ChamadoService;
    import java.util.Scanner;


import java.time.LocalDateTime;
   
    import java.util.List;


    public class App { 

        private static void iniciarTelegram(List<Estacao> estacoes, List<ATM> atms, List<Problema> problemas) throws Exception {

    String token = System.getenv("BOT_TELEGRAM_TOKEN");

    if (token == null || token.isBlank()) {
        throw new IllegalStateException("Token do Telegram não configurado!");
    }

    try (TelegramBotsLongPollingApplication botsApplication =
            new TelegramBotsLongPollingApplication()) {

        botsApplication.registerBot(token, new BotTelegram(token, estacoes, atms, problemas));

        System.out.println("Bot de Chamados iniciado!");

        Thread.currentThread().join(); 
    }
}

       
        public static void main(String[] args) {


            
           

            EstacaoDAO estacaoDAO = new EstacaoDAO();

            AtmsDAO atmsDAO = new AtmsDAO();

            ProblemasDAO problemasDAO = new ProblemasDAO();
try{
            List<Estacao> estacoes = estacaoDAO.listarTodas();

            List<ATM> atms = atmsDAO.listarTodas();

            

            for (Estacao estacao : estacoes) {// Loop through each station
                for (ATM atm : atms) {
                    if (atm.getEstacao().getId() == estacao.getId()) {
                        estacao.adicionarATM(atm);// Add the ATM to the station if it belongs to that station
                    }
                    
                }

            }
            List<Problema> problemas = problemasDAO.listarTodos();
           for (ATM atm : atms) {

    
            for (Problema problema : problemas) {
        
        if (problema.getModeloid() == atm.getModelo().getId()) {
            atm.getModelo().adicionarProblema(problema);
            
        }
    }
}
if (args.length > 0 && args[0].equalsIgnoreCase("telegram")) {

    
    iniciarTelegram(estacoes, atms, problemas);

} else {

    


           
//Chamada dos metodos
ChamadoService chamados = new ChamadoService();

LocalDateTime inicioConversa = chamados.obterDataHoraAtual();         

Scanner scanner = new Scanner(System.in);
ConsoleUI console = new ConsoleUI();
console.apresentarEstacoes(estacaoDAO.listarTodas());

Estacao estacaoEscolhida = console.selecionarEstacao(estacoes,scanner );

EstacaoService estacaoService = new EstacaoService();

while(estacaoService.verificarEstacao(estacaoEscolhida)){
    System.out.println("A estação não possui ATMs cadastradas");
  
    console.apresentarEstacoes(estacaoDAO.listarTodas()); 

    estacaoEscolhida = console.selecionarEstacao(estacoes, scanner);
   
    
}


console.apresentarATMs(estacaoEscolhida);


ATM atmEscolhida = console.selecionarATM(estacaoEscolhida,scanner); 
console.apresentarProblemas(atmEscolhida);
Problema problemaEscolhido = console.selecionarProblema(atmEscolhida, scanner);



 Chamado chamado = chamados.criarChamado(
    atmEscolhida,
    problemaEscolhido,
    inicioConversa
);



console.apresentarCabecalho(chamado);
}} catch (Exception e) {
    System.out.println("Ocorreu um erro: " + e.getMessage());
    e.printStackTrace();
} 
    
}

}
   
    

 



        




    
 


    

 



    

        
        
        






      
        

    
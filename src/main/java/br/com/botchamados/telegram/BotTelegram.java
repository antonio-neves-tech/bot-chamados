
package br.com.botchamados.telegram;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import br.com.botchamados.model.Estacao;
import br.com.botchamados.model.ATM;
import br.com.botchamados.model.Chamado;
import br.com.botchamados.model.Problema;
import br.com.botchamados.service.FormatadorChamado;
import java.util.List;
import java.time.LocalDateTime;
import java.util.ArrayList;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

public class BotTelegram implements LongPollingSingleThreadUpdateConsumer {

    private InlineKeyboardMarkup criarTecladoEstacoes() {

   List<InlineKeyboardRow> teclado = new ArrayList<>();
InlineKeyboardRow linha = new InlineKeyboardRow();

for (Estacao estacao : estacoes) {
        InlineKeyboardButton botao = InlineKeyboardButton.builder()
        .text(estacao.getNome())
        .callbackData("estacao_" + estacao.getId())
        .build();
   linha.add(botao);

   if (linha.size() == 2) {
    teclado.add(linha);
    linha = new InlineKeyboardRow();
}
}
 
    if (!linha.isEmpty()) { 
    teclado.add(linha);

    }

    return InlineKeyboardMarkup.builder()
            .keyboard(teclado)
            .build();


    }
    private InlineKeyboardMarkup criarTecladoATMs ( Estacao estacaoSelecionada){
        List<InlineKeyboardRow> teclado = new ArrayList<>();
        InlineKeyboardRow linha = new InlineKeyboardRow();

for (ATM atm: atms) {
    if (atm.getEstacao().getId() == estacaoSelecionada.getId()) {
        InlineKeyboardButton botao = InlineKeyboardButton.builder()
        .text(atm.getNumero())
        .callbackData("Atm_" + atm.getId())
        .build();
   linha.add(botao);

   }
}if (linha.size() == 1) {
    teclado.add(linha);
    linha = new InlineKeyboardRow();
}
 
    if (!linha.isEmpty()) { 
    teclado.add(linha);

    }

    return InlineKeyboardMarkup.builder()
            .keyboard(teclado)
            .build();
    }

    private InlineKeyboardMarkup criarTecladoProblemas (ATM atmSelecionada){
         List<InlineKeyboardRow> teclado = new ArrayList<>();
        InlineKeyboardRow linha = new InlineKeyboardRow();
     
        
        for(Problema problema : atmSelecionada.getModelo().getProblemas()){
           

           String resultado = problema.isEscalonado() == true ? "Escalonado" : "";  
                 
                    InlineKeyboardButton botao = InlineKeyboardButton.builder()
                    .text( problema.getDescricao() + "|" + (resultado) )
                    .callbackData("Problemas_" + atmSelecionada.getEstacao().getId() + "_" + problema.getId() + "_" + atmSelecionada.getId())
                    .build();
                linha.add(botao);
               
                if (linha.size() == 1) {
                 teclado.add(linha);
                 linha = new InlineKeyboardRow();
}
 
                 } 
           if (!linha.isEmpty()) { 
                teclado.add(linha);

    }
       
                 return InlineKeyboardMarkup.builder()
                 .keyboard(teclado)
                 .build(); 
    
    }

     private final FormatadorChamado formatadorChamado = new FormatadorChamado();

   private SendMessage criarChamado( Chamado chamado,Long chatId){
  
         String textoRelatorio = formatadorChamado.formatar(chamado);

         

       return SendMessage.builder() 
                 .text(textoRelatorio)
                 .chatId(chatId)
                 .parseMode("HTML")
                 .build();
                  

    }
    
    
    

    private final TelegramClient telegramClient;
    private List<Estacao> estacoes;
    private List<ATM> atms;
    private List<Problema> problemas;
   
    

    public BotTelegram(String token,List<Estacao> estacoes, List<ATM> atms, List<Problema> problemas) {

        telegramClient = new OkHttpTelegramClient(token);

        this.estacoes= estacoes;
        this.atms=atms;
        this.problemas=problemas;
        
        
    }

    @Override
    public void consume(Update update) {
    
        if (update.hasMessage() && update.getMessage().hasText()) {

            long chatId = update.getMessage().getChatId();

            String texto = update.getMessage().getText();
            

            if (texto.equals("/start")) {

                SendMessage mensagem = SendMessage.builder()
                        .chatId(chatId)
                        .text("Olá! Bem-vindo ao Bot de Chamados!\n\nVamos abrir um chamado?")
                        .replyMarkup(criarTecladoEstacoes())
                        .build();
                try {
                    telegramClient.execute(mensagem);
                } catch (TelegramApiException e) {
                    e.printStackTrace();
                }
            }
        }
        
        if(update.hasCallbackQuery()){
            
            long chatId = update.getCallbackQuery()
                        .getMessage()
                        .getChatId();

            String dados = update.getCallbackQuery().getData();
            

            if (dados.startsWith("estacao_")) {
            String idTexto = dados.substring(8);


            int idEstacao = Integer.parseInt(idTexto);
             
               
        for ( Estacao estacao:estacoes ){
            if ( estacao.getId() == idEstacao){

                String nomeEstacao = estacao.getNome();
               
                
                
                SendMessage sm = SendMessage.builder()
                        .chatId(chatId)
                        .text("Você selecionou a estação:"  + nomeEstacao)
                        .build();
                try {
                    telegramClient.execute(sm);
                } catch (TelegramApiException e) {
                    e.printStackTrace();
                }
                   
                   
                  
                    SendMessage msg = SendMessage.builder()
                    .chatId(chatId)
                    .text("ATMs da estação: " + nomeEstacao)
                    .replyMarkup(criarTecladoATMs(estacao))
                    .build();
                        
                   

                        try{
                            telegramClient.execute(msg);
                        }catch (TelegramApiException e) {
                    e.printStackTrace();
                }
            }
        }
        }
        else if (dados.startsWith("Atm_")){
            
            String idText = dados.substring(4);
            int idAtm = Integer.parseInt(idText);
            
            
                for (ATM atm : atms){
                    
             String numeroAtm = atm.getNumero();

             if(atm.getId() == idAtm ){
                SendMessage sm = SendMessage.builder()
                        .chatId(chatId)
                        .text("Selecionou a ATM:" + numeroAtm)
                        .replyMarkup(criarTecladoProblemas(atm))
                        .build();
                try {
                    telegramClient.execute(sm);
                } catch (TelegramApiException e) {
                    e.printStackTrace(); 
                     
                }
            }
        }
    }

                else if (dados.startsWith("Problemas_")){

                    

                 String[] idTex = dados.split("_");
                 int idProblema = Integer.parseInt(idTex[2]);
                 int idAtm = Integer.parseInt(idTex[3]);
                 
                 LocalDateTime iniciarConversa = LocalDateTime.now();
                 String descricao = "So";
                 
                 //Java Stream 
                Problema problemaEscolhido = problemas.stream()
                .filter(p -> p.getId() == idProblema)
                .findFirst()
                .orElse(null);

               

                   

                ATM atmEscolhida = atms.stream()
                .filter(a -> a.getId() == idAtm)
                .findFirst()
                .orElse(null);

                
    

    // Monta o objeto Chamado com os dados coletados
    Chamado novoChamado = new Chamado(atmEscolhida,problemaEscolhido,iniciarConversa,descricao);

    // Gera e envia a mensagem usando o formatador
    SendMessage message = criarChamado(novoChamado,chatId);
                        
                try {
                    telegramClient.execute(message);
                } catch (TelegramApiException e) {
                    e.printStackTrace(); 
                     
                }
        
    
                
            }
            
                
            
             
                    }
                }
            }
                


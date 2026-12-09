package br.com.botchamados.service;

import br.com.botchamados.model.Chamado;
import java.time.format.DateTimeFormatter;

public class FormatadorChamado {

    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    public String formatar(Chamado chamado) {
        String operacional = chamado.isEqOperacional() ? "✅ Sim" : "❌ Não";

        // Trata horários nulos caso o chamado ainda esteja em aberto
        String inicio = chamado.getHorarioInicial() != null 
                ? chamado.getHorarioInicial().format(FORMATO_HORA) : "--:--";
        String fim = chamado.getHorarioFinal() != null 
                ? chamado.getHorarioFinal().format(FORMATO_HORA) : "Em andamento";

        StringBuilder sb = new StringBuilder();
        sb.append("📋 <b>RELATÓRIO DO CHAMADO</b>\n");
        sb.append("────────────────────\n\n");

        sb.append("🚉 <b>Estação:</b> ").append(escaparHtml(chamado.getAtm().getEstacao().getNome())).append("\n");
        sb.append("🏧 <b>ATM:</b> <code>").append(escaparHtml(chamado.getAtm().getNumero())).append("</code>\n");
        sb.append("⚙️ <b>EQ. Operacional:</b> ").append(operacional).append("\n");
        sb.append("🕒 <b>Horário Inicial:</b> ").append(inicio).append("\n");
        sb.append("   <b>Horário Final:</b> ").append(fim).append("\n");
        sb.append("👤 <b>Autorizado por:</b> ").append(escaparHtml(chamado.getAutorizadoPor())).append("\n");
        sb.append("   <b>Categoria:</b> ").append(escaparHtml(chamado.getCategoria())).append("\n\n");

        sb.append("⚠️ <b>Problema:</b>\n");
        sb.append(escaparHtml(chamado.getProblema().getDescricao())).append("\n\n");

        sb.append("🛠️ <b>Tratativa:</b>\n");
        sb.append("<blockquote>").append(escaparHtml(chamado.getTratativa())).append("</blockquote>");

        return sb.toString();
    }

    private String escaparHtml(String texto) {
        if (texto == null) return "Não informado";
        return texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;");
    }
}

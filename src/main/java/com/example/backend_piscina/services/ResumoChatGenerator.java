package com.example.backend_piscina.services;
import java.util.List;
import org.springframework.stereotype.Component;
import com.example.backend_piscina.entities.Mensagem;

@Component
public class ResumoChatGenerator {

    private static final int LIMITE_MENSAGENS = 30;
    private static final int LIMITE_CARACTERES = 2500;
    private static final String REMETENTE_DESCONHECIDO = "desconhecido";
    private static final String SUFIXO_TRUNCAMENTO = "...";

    public String gerarResumoSimples(List<Mensagem> msgs) {
        int start = Math.max(0, msgs.size() - LIMITE_MENSAGENS);
        StringBuilder sb = new StringBuilder();

        for (int i = start; i < msgs.size(); i++) {
            Mensagem m = msgs.get(i);
            String remetente = (m.getRemetente() == null)
                    ? REMETENTE_DESCONHECIDO
                    : m.getRemetente();
            String texto = (m.getConteudo_texto() == null) ? "" : m.getConteudo_texto();
            sb.append(remetente).append(": ").append(texto).append("\n");
        }

        String textoFinal = sb.toString();
        return textoFinal.length() > LIMITE_CARACTERES
                ? textoFinal.substring(0, LIMITE_CARACTERES) + SUFIXO_TRUNCAMENTO
                : textoFinal;
    }
}
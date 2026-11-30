package com.example.backend_piscina.controllers;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.example.backend_piscina.dtos.MensagemInput;
import com.example.backend_piscina.dtos.MensagemDTO;
import com.example.backend_piscina.services.MensagemService;

@RestController
@RequestMapping("/mensagens")
public class MensagemController {

    private final MensagemService mensagemService;

    public MensagemController(MensagemService mensagemService) {
        this.mensagemService = mensagemService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public MensagemDTO criarMensagem(
            @RequestParam("idConversa") UUID idConversa,
            @RequestParam("remetente") String remetente,
            @RequestParam("conteudo_texto") String conteudoTexto,
            @RequestParam(value = "imagem", required = false) MultipartFile imagem) throws IOException {

        byte[] imagemBytes = null;
        if (imagem != null && !imagem.isEmpty()) {
            imagemBytes = imagem.getBytes();
        }

        MensagemInput input = new MensagemInput(
            idConversa, remetente, conteudoTexto, imagemBytes);

        return mensagemService.criarMensagem(input);
    }



    @GetMapping("/conversa/{idConversa}")
    public List<MensagemDTO> getMensagensByConversa(@PathVariable UUID idConversa) {
        return mensagemService.getMensagensByConversa(idConversa);
    }
}

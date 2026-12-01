package com.example.backend_piscina.controllers;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.backend_piscina.services.MensagemService;
import com.example.backend_piscina.dtos.ConversaCreateDTO;
import com.example.backend_piscina.dtos.ConversaDTO;
import com.example.backend_piscina.dtos.MensagemCreateDTO;
import com.example.backend_piscina.dtos.MensagemDTO;
import com.example.backend_piscina.services.ConversaService;

@RestController
@RequestMapping("/conversas")
public class ConversaController {

    private final ConversaService conversaService;
    private final MensagemService mensagemService;

    public ConversaController(ConversaService conversaService,
                              MensagemService mensagemService) {
        this.conversaService = conversaService;
        this.mensagemService = mensagemService;
    }

    @PostMapping("/conversas")
    public ResponseEntity<ConversaDTO> criarConversa(@RequestBody ConversaCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(conversaService.criarConversa(dto));
    }

    @GetMapping("/clientes/{idCliente}/conversas/ultima")
    public ResponseEntity<ConversaDTO> ultima(@PathVariable UUID idCliente) {
        return ResponseEntity.ok(conversaService.ultimaConversa(idCliente));
    }

    @PostMapping("/conversas/{idConversa}/mensagens")
    public ResponseEntity<MensagemDTO> salvar(
            @PathVariable UUID idConversa,
            @RequestBody MensagemCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mensagemService.criarMensagem(idConversa, dto));
    }

    @GetMapping("/conversas/{idConversa}/mensagens")
    public ResponseEntity<List<MensagemDTO>> listar(
            @PathVariable UUID idConversa,
            @RequestParam UUID idCliente) {
        return ResponseEntity.ok(
                mensagemService.listarMensagens(idConversa, idCliente));
    }
}

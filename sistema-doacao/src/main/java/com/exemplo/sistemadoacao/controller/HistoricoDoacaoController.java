package com.exemplo.sistemadoacao.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/historico")
public class HistoricoDoacaoController {

    private final HistoricoDoacaoService historicoService;

    public HistoricoDoacaoController(HistoricoDoacaoService historicoService) {
        this.historicoService = historicoService;
    }

    // Registrar doação concluída
    @PostMapping
    public ResponseEntity<HistoricoDoacao> registrarDoacao(@RequestBody HistoricoDoacao historicoDoacao) {
        return ResponseEntity.ok(historicoService.registrarDoacao(historicoDoacao));
    }

    // Listar histórico por doador
    @GetMapping("/doador/{doadorId}")
    public ResponseEntity<List<HistoricoDoacao>> listarHistorico(@PathVariable Long doadorId) {
        return ResponseEntity.ok(historicoService.listarPorDoador(doadorId));
    }
}


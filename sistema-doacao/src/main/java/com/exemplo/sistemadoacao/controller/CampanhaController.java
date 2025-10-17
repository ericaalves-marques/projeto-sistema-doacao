package com.exemplo.sistemadoacao.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/campanhas")
public class CampanhaController {

    private final CampanhaService campanhaService;

    public CampanhaController(CampanhaService campanhaService) {
        this.campanhaService = campanhaService;
    }

    @PostMapping
    public ResponseEntity<Campanha> criarCampanha(@RequestBody Campanha campanha) {
        return ResponseEntity.ok(campanhaService.salvar(campanha));
    }

    @GetMapping
    public ResponseEntity<List<Campanha>> listarCampanhas() {
        return ResponseEntity.ok(campanhaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Campanha> buscarCampanha(@PathVariable Long id) {
        return campanhaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletarCampanha(@PathVariable Long id) {
        campanhaService.deletar(id);
        return ResponseEntity.ok("Campanha deletada com sucesso!");
    }
}

package com.exemplo.sistemadoacao.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doadores")
public class DoadorController {

    private final DoadorService doadorService;

    public DoadorController(DoadorService doadorService) {
        this.doadorService = doadorService;
    }

    // Criar/atualizar doador
    @PostMapping
    public ResponseEntity<Doador> criarDoador(@RequestBody Doador doador) {
        return ResponseEntity.ok(doadorService.salvarDoador(doador));
    }

    // Listar todos os doadores
    @GetMapping
    public ResponseEntity<List<Doador>> listarDoadores() {
        return ResponseEntity.ok(doadorService.listarTodos());
    }

    // Registrar doação
    @PostMapping("/{id}/doacoes")
    public ResponseEntity<String> registrarDoacao(@PathVariable Long id, @RequestBody Doacao doacao) {
        doadorService.registrarDoacao(id, doacao);
        return ResponseEntity.ok("Doação registrada com sucesso!");
    }

    // Alterar disponibilidade
    @PutMapping("/{id}/disponibilidade")
    public ResponseEntity<String> alterarDisponibilidade(@PathVariable Long id, @RequestParam boolean disponivel) {
        doadorService.alterarDisponibilidade(id, disponivel);
        return ResponseEntity.ok("Disponibilidade alterada com sucesso!");
    }

    // Listar histórico de doações
    @GetMapping("/{id}/historico")
    public ResponseEntity<List<Doacao>> listarHistorico(@PathVariable Long id) {
        Doador doador = doadorService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Doador não encontrado"));
        return ResponseEntity.ok(doador.getHistoricoDoacoes());
    }
}

package com.exemplo.sistemadoacao.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hemocentros")
public class HemocentroController {

    private final HemocentroService hemocentroService;

    public HemocentroController(HemocentroService hemocentroService) {
        this.hemocentroService = hemocentroService;
    }

    @PostMapping
    public ResponseEntity<Hemocentro> criarHemocentro(@RequestBody Hemocentro hemocentro) {
        return ResponseEntity.ok(hemocentroService.salvar(hemocentro));
    }

    @GetMapping
    public ResponseEntity<List<Hemocentro>> listarHemocentros() {
        return ResponseEntity.ok(hemocentroService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Hemocentro> buscarHemocentro(@PathVariable Long id) {
        return hemocentroService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletarHemocentro(@PathVariable Long id) {
        hemocentroService.deletar(id);
        return ResponseEntity.ok("Hemocentro deletado com sucesso!");
    }
}

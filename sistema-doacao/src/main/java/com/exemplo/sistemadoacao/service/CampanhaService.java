package com.exemplo.sistemadoacao.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CampanhaService {

    private final CampanhaRepository campanhaRepository;

    public CampanhaService(CampanhaRepository campanhaRepository) {
        this.campanhaRepository = campanhaRepository;
    }

    public Campanha salvar(Campanha campanha) {
        return campanhaRepository.save(campanha);
    }

    public List<Campanha> listarTodas() {
        return campanhaRepository.findAll();
    }

    public Optional<Campanha> buscarPorId(Long id) {
        return campanhaRepository.findById(id);
    }

    public void deletar(Long id) {
        campanhaRepository.deleteById(id);
    }
}

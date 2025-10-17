package com.exemplo.sistemadoacao.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HemocentroService {

    private final HemocentroRepository hemocentroRepository;

    public HemocentroService(HemocentroRepository hemocentroRepository) {
        this.hemocentroRepository = hemocentroRepository;
    }

    public Hemocentro salvar(Hemocentro hemocentro) {
        return hemocentroRepository.save(hemocentro);
    }

    public List<Hemocentro> listarTodos() {
        return hemocentroRepository.findAll();
    }

    public Optional<Hemocentro> buscarPorId(Long id) {
        return hemocentroRepository.findById(id);
    }

    public void deletar(Long id) {
        hemocentroRepository.deleteById(id);
    }
}

package com.exemplo.sistemadoacao.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DoadorService {

    private final DoadorRepository doadorRepository;

    public DoadorService(DoadorRepository doadorRepository) {
        this.doadorRepository = doadorRepository;
    }

    // Salvar ou atualizar um doador
    public Doador salvarDoador(Doador doador) {
        return doadorRepository.save(doador);
    }

    // Buscar doador por ID
    public Optional<Doador> buscarPorId(Long id) {
        return doadorRepository.findById(id);
    }

    // Listar todos os doadores
    public List<Doador> listarTodos() {
        return doadorRepository.findAll();
    }

    // Registrar uma nova doação
    @Transactional
    public void registrarDoacao(Long doadorId, Doacao doacao) {
        Doador doador = doadorRepository.findById(doadorId)
                .orElseThrow(() -> new RuntimeException("Doador não encontrado"));
        doador.registrarDoacao(doacao);
        doadorRepository.save(doador);
    }

    // Alterar disponibilidade
    @Transactional
    public void alterarDisponibilidade(Long doadorId, boolean disponivel) {
        Doador doador = doadorRepository.findById(doadorId)
                .orElseThrow(() -> new RuntimeException("Doador não encontrado"));
        doador.setDisponivel(disponivel);
        doadorRepository.save(doador);
    }
}


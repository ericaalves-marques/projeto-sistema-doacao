package com.exemplo.sistemadoacao.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final DoadorRepository doadorRepository;
    private final HemocentroRepository hemocentroRepository;

    public AgendamentoService(AgendamentoRepository agendamentoRepository,
                              DoadorRepository doadorRepository,
                              HemocentroRepository hemocentroRepository) {
        this.agendamentoRepository = agendamentoRepository;
        this.doadorRepository = doadorRepository;
        this.hemocentroRepository = hemocentroRepository;
    }

    @Transactional
    public Agendamento criarAgendamento(Long doadorId, Long hemocentroId, 
                                        LocalDate data, LocalTime horario) {

        Doador doador = doadorRepository.findById(doadorId)
                .orElseThrow(() -> new RuntimeException("Doador não encontrado"));

        Hemocentro hemocentro = hemocentroRepository.findById(hemocentroId)
                .orElseThrow(() -> new RuntimeException("Hemocentro não encontrado"));

        Agendamento agendamento = new Agendamento(doador, hemocentro, data, horario, "Agendado");
        return agendamentoRepository.save(agendamento);
    }

    public List<Agendamento> listarTodos() {
        return agendamentoRepository.findAll();
    }

    public Optional<Agendamento> buscarPorId(Long id) {
        return agendamentoRepository.findById(id);
    }

    public void cancelarAgendamento(Long id) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));
        agendamento.setStatus("Cancelado");
        agendamentoRepository.save(agendamento);
    }
}


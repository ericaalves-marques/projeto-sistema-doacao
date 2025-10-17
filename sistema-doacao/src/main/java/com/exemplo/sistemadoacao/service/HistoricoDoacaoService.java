package com.exemplo.sistemadoacao.service;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HistoricoDoacaoService {

    private final HistoricoDoacaoRepository historicoRepository;

    public HistoricoDoacaoService(HistoricoDoacaoRepository historicoRepository) {
        this.historicoRepository = historicoRepository;
    }

    public HistoricoDoacao registrarDoacao(HistoricoDoacao historicoDoacao) {
        return historicoRepository.save(historicoDoacao);
    }

    public List<HistoricoDoacao> listarPorDoador(Long doadorId) {
        return historicoRepository.findByDoadorId(doadorId);
    }
}

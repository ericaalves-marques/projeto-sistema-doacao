package com.exemplo.sistemadoacao.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "historico_doacoes")
public class HistoricoDoacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relacionamento com Doador
    @ManyToOne
    @JoinColumn(name = "doador_id")
    private Doador doador;

    // Relacionamento com Hemocentro
    @ManyToOne
    @JoinColumn(name = "hemocentro_id")
    private Hemocentro hemocentro;

    private LocalDate dataDoacao;
    private String observacoes;

    // Construtor padrão
    public HistoricoDoacao() {}

    public HistoricoDoacao(Doador doador, Hemocentro hemocentro, LocalDate dataDoacao, String observacoes) {
        this.doador = doador;
        this.hemocentro = hemocentro;
        this.dataDoacao = dataDoacao;
        this.observacoes = observacoes;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public Doador getDoador() {
        return doador;
    }

    public void setDoador(Doador doador) {
        this.doador = doador;
    }

    public Hemocentro getHemocentro() {
        return hemocentro;
    }

    public void setHemocentro(Hemocentro hemocentro) {
        this.hemocentro = hemocentro;
    }

    public LocalDate getDataDoacao() {
        return dataDoacao;
    }

    public void setDataDoacao(LocalDate dataDoacao) {
        this.dataDoacao = dataDoacao;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}

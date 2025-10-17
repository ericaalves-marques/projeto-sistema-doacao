package com.exemplo.sistemadoacao.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "campanhas")
public class Campanha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descricao;
    private String local;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String tipoPrioritario; // tipo sanguíneo prioritário

    // Relacionamento com Hemocentro
    @ManyToOne
    @JoinColumn(name = "hemocentro_id")
    private Hemocentro hemocentro;

    // Construtor padrão
    public Campanha() {}

    public Campanha(String titulo, String descricao, String local, LocalDate dataInicio, LocalDate dataFim, String tipoPrioritario, Hemocentro hemocentro) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.local = local;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.tipoPrioritario = tipoPrioritario;
        this.hemocentro = hemocentro;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public String getTipoPrioritario() {
        return tipoPrioritario;
    }

    public void setTipoPrioritario(String tipoPrioritario) {
        this.tipoPrioritario = tipoPrioritario;
    }

    public Hemocentro getHemocentro() {
        return hemocentro;
    }

    public void setHemocentro(Hemocentro hemocentro) {
        this.hemocentro = hemocentro;
    }
}

package com.exemplo.sistemadoacao.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "agendamentos")
public class Agendamento {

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

    private LocalDate data;
    private LocalTime horario;

    private String status; // Ex.: "Agendado", "Concluído", "Cancelado"

    // Construtor padrão
    public Agendamento() {}

    public Agendamento(Doador doador, Hemocentro hemocentro, LocalDate data, LocalTime horario, String status) {
        this.doador = doador;
        this.hemocentro = hemocentro;
        this.data = data;
        this.horario = horario;
        this.status = status;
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

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public void setHorario(LocalTime horario) {
        this.horario = horario;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

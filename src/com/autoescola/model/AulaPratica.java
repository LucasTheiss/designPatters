package com.autoescola.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "aulas_praticas")
public class AulaPratica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataHora;
    private Integer duracaoHoras;
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "instrutor_id", nullable = false)
    private Instrutor instrutor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veiculo_id", nullable = false)
    private Veiculo veiculoUtilizado;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agendamento_id", unique = true, nullable = false)
    private Agendamento agendamentoPai;

    public void setId(Long id) {
        this.id = id;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public void setDuracaoHoras(Integer duracaoHoras) {
        this.duracaoHoras = duracaoHoras;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setInstrutor(Instrutor instrutor) {
        this.instrutor = instrutor;
    }

    public void setVeiculoUtilizado(Veiculo veiculoUtilizado) {
        this.veiculoUtilizado = veiculoUtilizado;
    }

    public void setAgendamentoPai(Agendamento agendamentoPai) {
        this.agendamentoPai = agendamentoPai;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public Integer getDuracaoHoras() {
        return duracaoHoras;
    }

    public String getStatus() {
        return status;
    }

    public Instrutor getInstrutor() {
        return instrutor;
    }

    public Veiculo getVeiculoUtilizado() {
        return veiculoUtilizado;
    }

    public Agendamento getAgendamentoPai() {
        return agendamentoPai;
    }

// Construtores, Getters e Setters
}
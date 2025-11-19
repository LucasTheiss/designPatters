package com.autoescola.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "agendamentos")
public class Agendamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;
    private LocalDateTime dataHora;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidato_id", nullable = false)
    private Candidato candidato;

    @OneToOne(mappedBy = "agendamentoPai", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private AulaPratica aulaAssociada;

    public Long getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public Candidato getCandidato() {
        return candidato;
    }

    public AulaPratica getAulaAssociada() {
        return aulaAssociada;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public void setCandidato(Candidato candidato) {
        this.candidato = candidato;
    }

    public void setAulaAssociada(AulaPratica aulaAssociada) {
        this.aulaAssociada = aulaAssociada;
    }
}
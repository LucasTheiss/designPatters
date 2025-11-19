package com.autoescola.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "exames")
public class Exame {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo; // Teórico, Prático
    private LocalDate dataExame;
    private String resultado; // Aprovado, Reprovado

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidato_id", nullable = false)
    private Candidato candidato;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veiculo_id") // Opcional para exames práticos
    private Veiculo veiculoUsado;

    public void setId(Long id) {
        this.id = id;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setDataExame(LocalDate dataExame) {
        this.dataExame = dataExame;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public void setCandidato(Candidato candidato) {
        this.candidato = candidato;
    }

    public void setVeiculoUsado(Veiculo veiculoUsado) {
        this.veiculoUsado = veiculoUsado;
    }

    public Long getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public LocalDate getDataExame() {
        return dataExame;
    }

    public String getResultado() {
        return resultado;
    }

    public Candidato getCandidato() {
        return candidato;
    }

    public Veiculo getVeiculoUsado() {
        return veiculoUsado;
    }
}
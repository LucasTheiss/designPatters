package com.autoescola.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "categorias_cnh")
public class CategoriaCNH {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String nome; // A, B, C, D, E

    private String descricao;

    @OneToMany(mappedBy = "categoriaPretendida")
    private List<Candidato> candidatosInteressados;

    @OneToMany(mappedBy = "categoria")
    private List<Veiculo> veiculosAptos;

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setCandidatosInteressados(List<Candidato> candidatosInteressados) {
        this.candidatosInteressados = candidatosInteressados;
    }

    public void setVeiculosAptos(List<Veiculo> veiculosAptos) {
        this.veiculosAptos = veiculosAptos;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public List<Candidato> getCandidatosInteressados() {
        return candidatosInteressados;
    }

    public List<Veiculo> getVeiculosAptos() {
        return veiculosAptos;
    }
}
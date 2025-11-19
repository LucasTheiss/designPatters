package com.autoescola.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "candidatos")
public class Candidato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(unique = true, nullable = false)
    private String cpf;

    private LocalDate dataNascimento;

    @ManyToOne
    @JoinColumn(name = "categoria_pretendida_id")
    private CategoriaCNH categoriaPretendida;

    @OneToMany(mappedBy = "candidato", cascade = CascadeType.ALL)
    private List<Agendamento> agendamentos = new ArrayList<>();

    @OneToMany(mappedBy = "candidato", cascade = CascadeType.ALL)
    private List<Exame> historicoExames = new ArrayList<>();

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public void setCategoriaPretendida(CategoriaCNH categoriaPretendida) {
        this.categoriaPretendida = categoriaPretendida;
    }

    public void setAgendamentos(List<Agendamento> agendamentos) {
        this.agendamentos = agendamentos;
    }

    public void setHistoricoExames(List<Exame> historicoExames) {
        this.historicoExames = historicoExames;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public CategoriaCNH getCategoriaPretendida() {
        return categoriaPretendida;
    }

    public List<Agendamento> getAgendamentos() {
        return agendamentos;
    }

    public List<Exame> getHistoricoExames() {
        return historicoExames;
    }
}
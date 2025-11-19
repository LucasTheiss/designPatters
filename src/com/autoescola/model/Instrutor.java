package com.autoescola.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "instrutores")
public class Instrutor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true, nullable = false)
    private String registroDetran;

    private String especialidade; // Ex: Carro, Moto

    @OneToMany(mappedBy = "instrutor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AulaPratica> aulasAtribuidas;

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setRegistroDetran(String registroDetran) {
        this.registroDetran = registroDetran;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public void setAulasAtribuidas(List<AulaPratica> aulasAtribuidas) {
        this.aulasAtribuidas = aulasAtribuidas;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getRegistroDetran() {
        return registroDetran;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public List<AulaPratica> getAulasAtribuidas() {
        return aulasAtribuidas;
    }
}
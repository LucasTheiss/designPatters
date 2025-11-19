package com.autoescola.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "veiculos")
public class Veiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String placa;

    private String marca;
    private String modelo;
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_cnh_id")
    private CategoriaCNH categoria;

    @OneToMany(mappedBy = "veiculoUtilizado")
    private List<AulaPratica> aulas;

    // CORREÇÃO: Adicionando o relacionamento com Exame
    @OneToMany(mappedBy = "veiculoUsado")
    private List<Exame> exames;

    public List getExames(){
        return exames;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCategoria(CategoriaCNH categoria) {
        this.categoria = categoria;
    }

    public void setAulas(List<AulaPratica> aulas) {
        this.aulas = aulas;
    }

    public Long getId() {
        return id;
    }

    public String getPlaca() {
        return placa;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getStatus() {
        return status;
    }

    public CategoriaCNH getCategoria() {
        return categoria;
    }

    public List<AulaPratica> getAulas() {
        return aulas;
    }
}
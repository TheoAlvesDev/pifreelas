package com.example.freelasdb.freelasdb.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.LocalDateTime;



@Entity
@Table(name = "servicos")
public class Servico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_servicos")
    private Integer id;

    @NotNull
    @Size(max = 45)
    private String descricao;

    @NotNull
    @Size(max = 45)
    private String categoria;

    @FutureOrPresent
    private LocalDateTime dataDisponibilidade;

    // Relacionamento com User (mapeado para usuarios no banco de dados)
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false) // Define a chave estrangeira
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"}) // Evita problemas de serialização
    @JsonBackReference
    private User usuario;

    @PrePersist
    protected void prePersist(){
        if (this.dataDisponibilidade == null) {
            this.dataDisponibilidade = LocalDateTime.now();
        }
    }

    // Getters e Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public LocalDateTime getDataDisponibilidade() {
        return dataDisponibilidade;
    }

    public void setDataDisponibilidade(LocalDateTime dataDisponibilidade) {
        this.dataDisponibilidade = dataDisponibilidade;
    }

    public User getUsuario() {
        return usuario;
    }

    public void setUsuario(User usuario) {
        this.usuario = usuario;
    }
}

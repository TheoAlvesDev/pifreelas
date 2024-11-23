package com.example.freelasdb.freelasdb.model;


import java.time.LocalDateTime;

public class ServicoDTO {
    private String descricao;
    private String categoria;
    private LocalDateTime dataDisponibilidade;
    private Long idUsuario; // Aqui vai apenas o ID do usuário

    // Getters e Setters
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

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }
}
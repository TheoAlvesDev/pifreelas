package com.example.freelasdb.freelasdb.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "solicitacoes")
public class Solicitacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_solicitacoes")
    private Integer idSolicitacao;

    private String descricaoSolicitacao;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "id_servicos")
    private Servico servico;

    @ManyToOne
    @JoinColumn(name = "id_usuario_cliente")
    private User usuarioCliente;

    private LocalDateTime dataCriacao;

    public enum Status {
        ABERTO, EM_ANDAMENTO, CONCLUIDO
    }

    @PrePersist
    protected void onCreate() {
        this.dataCriacao = LocalDateTime.now();
    }

    // Getters e Setters
    public Integer getIdSolicitacao() {
        return idSolicitacao;
    }

    public void setIdSolicitacao(Integer idSolicitacao) {
        this.idSolicitacao = idSolicitacao;
    }

    public String getDescricaoSolicitacao() {
        return descricaoSolicitacao;
    }

    public void setDescricaoSolicitacao(String descricaoSolicitacao) {
        this.descricaoSolicitacao = descricaoSolicitacao;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Servico getServico() {
        return servico;
    }

    public void setServico(Servico servico) {
        this.servico = servico;
    }

    public User getUsuarioCliente() {
        return usuarioCliente;
    }

    public void setUsuarioCliente(User usuarioCliente) {
        this.usuarioCliente = usuarioCliente;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }
}

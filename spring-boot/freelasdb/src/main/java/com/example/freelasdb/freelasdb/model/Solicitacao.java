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

    @Column(name = "data_solicitacao")
    private LocalDateTime dataSolicitacao;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "id_servicos")
    private Servico servico;

    @ManyToOne
    @JoinColumn(name = "id_usuario_cliente")
    private User usuarioCliente;


    @Column(name = "comentario", nullable = true)
    private String comentario;



    public enum Status {
        PEDENTE, RECUSADO, APROVADO
    }

   

    // Getters e Setters
    public Integer getIdSolicitacao() {
        return idSolicitacao;
    }

    public void setIdSolicitacao(Integer idSolicitacao) {
        this.idSolicitacao = idSolicitacao;
    }

    public LocalDateTime getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(LocalDateTime dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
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
    public User getUsuarioCliente(){
        return usuarioCliente;
    }
    public void setUsuarioCliente(User usuariocliente){
        this.usuarioCliente = usuariocliente;
    }

    public String getComentario(){
        return comentario;
    }

    public void setComentario(String comentario){
        this.comentario = comentario;
    }

   
}

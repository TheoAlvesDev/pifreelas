package com.example.freelasdb.freelasdb.service;


import com.example.freelasdb.freelasdb.model.Solicitacao;
import com.example.freelasdb.freelasdb.repository.SolicitacaoRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SolicitacaoService {

    private final SolicitacaoRepository solicitacaoRepository;

    public SolicitacaoService(SolicitacaoRepository solicitacaoRepository) {
        this.solicitacaoRepository = solicitacaoRepository;
    }

    public void createSolicitacao(Solicitacao solicitacao) {
        solicitacao.setStatus(Solicitacao.Status.PEDENTE);
        solicitacaoRepository.save(solicitacao);
    }

    public List<Solicitacao> listSolicitacoes() {
        return solicitacaoRepository.findAll();
    }

    public void updateStatus(Integer id, Solicitacao.Status status) {
        Solicitacao solicitacao = solicitacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitação não encontrada"));
        solicitacao.setStatus(status);
        solicitacaoRepository.save(solicitacao);
    }
    public void atualizarSolicitacao(Solicitacao solicitacao) {
        solicitacaoRepository.save(solicitacao);
    }

    public Solicitacao buscarPorId(Integer id){
        return solicitacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitacao não encontrada"));
    }


    public void deleteSolicitacao(Integer id) {
        solicitacaoRepository.deleteById(id);
    }
}

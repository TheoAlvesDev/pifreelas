package com.example.freelasdb.freelasdb.service;


import org.springframework.stereotype.Service;



import com.example.freelasdb.freelasdb.model.Servico;
import com.example.freelasdb.freelasdb.model.Solicitacao;
import com.example.freelasdb.freelasdb.model.User;
import com.example.freelasdb.freelasdb.repository.ServicoRepository;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class ServicoService {

   private final ServicoRepository servicoRepository;
   private final SolicitacaoService solicitacaoService;

   public ServicoService(ServicoRepository servicoRepository, SolicitacaoService solicitacaoService){
        this.servicoRepository = servicoRepository;
        this.solicitacaoService = solicitacaoService;
   }
   public Servico cadastrarServico(Servico servico){
        Servico novoServico = servicoRepository.save(servico);

        Solicitacao solicitacao = new Solicitacao();

        solicitacao.setServico(novoServico);
        solicitacao.setStatus(Solicitacao.Status.PEDENTE); // Define status inicial como "PEDENTE"
        solicitacao.setDataSolicitacao(LocalDateTime.now());
        solicitacao.setUsuarioCliente(novoServico.getUsuario());// Associa o mesmo usuário do serviço à solicitação
     
        solicitacaoService.createSolicitacao(solicitacao);

        return novoServico;
   }
   public List<Servico> listarServicos(){
        return servicoRepository.findAll();
   }
   
   public void atualizarServico(Servico servico) {
     // Validação se necessária, ex: verificar inconsistências
     if (servico.getId() == null) {
         throw new IllegalArgumentException("O ID do serviço é obrigatório para atualização.");
     }

     // Persistindo no banco
     servicoRepository.save(servico);
 }
   public void excluirServico(Integer id){
    servicoRepository.deleteById(id);
   }

   public Servico buscarServicoPorId(Integer id) {
     return servicoRepository.findById(id)
             .orElseThrow(() -> new RuntimeException("Serviço com ID " + id + " não encontrado."));
 }

 public Servico buscarServicoPorUsuario(User usuario) {
     return servicoRepository.findByUsuario(usuario)
             .orElseThrow(() -> new RuntimeException("Serviço não encontrado para o usuário: " + usuario.getEmail()));
 }

 
}

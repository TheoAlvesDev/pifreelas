package com.example.freelasdb.freelasdb.service;

import org.springframework.stereotype.Service;

import com.example.freelasdb.freelasdb.exception.ServicoNaoEncontradoException;
import com.example.freelasdb.freelasdb.model.Servico;
import com.example.freelasdb.freelasdb.repository.ServicoRepository;

import java.util.List;
@Service
public class ServicoService {

   private final ServicoRepository servicoRepository;

   public ServicoService(ServicoRepository servicoRepository){
        this.servicoRepository = servicoRepository;
   }
   public void cadastrarServico(Servico servico){
        servicoRepository.save(servico);
   }
   public List<Servico> listarServicos(){
        return servicoRepository.findAll();
   }
   public void atualizarServico(Integer id, Servico servicoAtualizado){
        Servico servico = servicoRepository.findById(id)
            .orElseThrow(() -> new ServicoNaoEncontradoException("Serviço com ID " + id + " não foi encontrado."));
        servico.setDescricao(servicoAtualizado.getDescricao());
        servico.setCategoria(servicoAtualizado.getCategoria());
        servico.setDataDisponibilidade(servicoAtualizado.getDataDisponibilidade());
        servicoRepository.save(servico);
   }
   public void excluirServico(Integer id){
    servicoRepository.deleteById(id);
   }
}

package com.example.freelasdb.freelasdb.controller;

import com.example.freelasdb.freelasdb.model.Servico;
import com.example.freelasdb.freelasdb.model.Solicitacao;
import com.example.freelasdb.freelasdb.model.SolicitacaoDTO;
import com.example.freelasdb.freelasdb.model.User;
import com.example.freelasdb.freelasdb.service.SolicitacaoService;
import com.example.freelasdb.freelasdb.service.ServicoService;
import com.example.freelasdb.freelasdb.service.UserService;

import jakarta.validation.Valid;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/solicitacoes")
public class SolicitacaoContoller {

    private final SolicitacaoService solicitacaoService;
    private final ServicoService servicoService;
    private final UserService userService;

    public SolicitacaoContoller(SolicitacaoService solicitacaoService, ServicoService servicoService, UserService userService) {
        this.solicitacaoService = solicitacaoService;
        this.servicoService = servicoService;
        this.userService = userService;
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_USER', 'ROLE_ADMIN')")
    public ResponseEntity<String> createSolicitation(
        @RequestParam Integer idServico, // Adicionando o ID do serviço como parâmetro
        @Valid @RequestBody Solicitacao solicitacao,
        @AuthenticationPrincipal UserDetails userDetails) {

        // Obtém o email do usuário autenticado
        String emailUsuario = userDetails.getUsername();

        // Busca o usuário pelo email
        User usuario = userService.buscarUsuarioPorEmail(emailUsuario);

        // Associa o usuário autenticado à solicitação
        solicitacao.setUsuarioCliente(usuario);// Associa o cliente à solicitação

        // Busca o serviço pelo ID
        Servico servico = servicoService.buscarServicoPorId(idServico);

        // Associa o serviço à solicitação
        solicitacao.setServico(servico);

        //Passar as informacoes de servico para a solicitacao
     


        // Salva a solicitação
        solicitacaoService.createSolicitacao(solicitacao);

        return ResponseEntity.ok("Solicitação criada com sucesso");
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
   public ResponseEntity<String> updateStatus(
        @PathVariable Integer id,
        @RequestBody SolicitacaoDTO solicitacaoDTO
) {
    // Busca a solicitação pelo ID
    Solicitacao solicitacao = solicitacaoService.buscarPorId(id);

    // Atualiza o status da solicitação
    solicitacao.setStatus(Solicitacao.Status.valueOf(solicitacaoDTO.getStatus()));

    // Trata o comentário em caso de recusa
    if (solicitacao.getStatus() == Solicitacao.Status.RECUSADO) {
        if (solicitacaoDTO.getComentario() == null || solicitacaoDTO.getComentario().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("É necessário fornecer um comentário ao recusar a solicitação.");
        }
        solicitacao.setComentario(solicitacaoDTO.getComentario());
    }

    // Salva a solicitação atualizada
    solicitacaoService.atualizarSolicitacao(solicitacao);

    return ResponseEntity.ok("Status da solicitação atualizado com sucesso.");
}

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_USER', 'ROLE_ADMIN')")
     public ResponseEntity<List<SolicitacaoDTO>> listarSolicitacoes() {
        List<Solicitacao> solicitacoes = solicitacaoService.listSolicitacoes();

        List<SolicitacaoDTO> solicitacaoDTOs = solicitacoes.stream().map(solicitacao -> {
            SolicitacaoDTO dto = new SolicitacaoDTO();
            dto.setIdSolicitacao(solicitacao.getIdSolicitacao());
            dto.setDataSolicitacao(solicitacao.getDataSolicitacao());
            dto.setStatus(solicitacao.getStatus().name());
            dto.setDescricaoServico(solicitacao.getServico().getDescricao());
            dto.setCategoriaServico(solicitacao.getServico().getCategoria());
            dto.setDataDisponibilidade(solicitacao.getServico().getDataDisponibilidade().toString());
            return dto;
        }).collect(Collectors.toList());

        return ResponseEntity.ok(solicitacaoDTOs);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteSolicitacao(@PathVariable Integer id) {
        solicitacaoService.deleteSolicitacao(id);
        return ResponseEntity.noContent().build();
    }
}

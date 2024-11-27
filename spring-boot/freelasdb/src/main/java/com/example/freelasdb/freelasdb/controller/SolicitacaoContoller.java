package com.example.freelasdb.freelasdb.controller;

import com.example.freelasdb.freelasdb.model.Servico;
import com.example.freelasdb.freelasdb.model.Solicitacao;
import com.example.freelasdb.freelasdb.model.User;
import com.example.freelasdb.freelasdb.service.SolicitacaoService;
import com.example.freelasdb.freelasdb.service.ServicoService;
import com.example.freelasdb.freelasdb.service.UserService;

import jakarta.validation.Valid;

import java.util.List;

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
        @RequestParam Solicitacao.Status status, @RequestParam(required = false) String comentario) {
        Solicitacao solicitacao = solicitacaoService.buscarPorId(id);
        solicitacao.setStatus(status);
        if(status == Solicitacao.Status.RECUSADO && comentario != null){
            solicitacao.setComentario(comentario);
        }
        solicitacaoService.atualizarSolicitacao(solicitacao);
        
        return ResponseEntity.ok("Status atualizado com sucesso");
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_USER', 'ROLE_ADMIN')")
    public ResponseEntity<List<Solicitacao>> listarSolicitacoes() {
    return ResponseEntity.ok(solicitacaoService.listSolicitacoes());
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteSolicitacao(@PathVariable Integer id) {
        solicitacaoService.deleteSolicitacao(id);
        return ResponseEntity.noContent().build();
    }
}

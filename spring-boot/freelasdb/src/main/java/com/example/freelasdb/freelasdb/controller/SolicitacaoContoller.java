package com.example.freelasdb.freelasdb.controller;

import com.example.freelasdb.freelasdb.model.Solicitacao;
import com.example.freelasdb.freelasdb.service.SolicitacaoService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/solicitacoes")
public class SolicitacaoContoller {

    private final SolicitacaoService solicitacaoService;

    public SolicitacaoContoller(SolicitacaoService solicitacaoService) {
        this.solicitacaoService = solicitacaoService;
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_USER', 'ROLE_ADMIN')")
    public ResponseEntity<String> createSolicitation(@Valid @RequestBody Solicitacao solicitacao) {
        solicitacaoService.createSolicitacao(solicitacao);
        return ResponseEntity.ok("Solicitação criada com sucesso");
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<String> updateStatus(
        @PathVariable Integer id, 
        @RequestParam Solicitacao.Status status) {
        solicitacaoService.updateStatus(id, status);
        return ResponseEntity.ok("Status atualizado com sucesso");
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteSolicitacao(@PathVariable Integer id) {
        solicitacaoService.deleteSolicitacao(id);
        return ResponseEntity.noContent().build();
    }
}
package com.example.freelasdb.freelasdb.controller;

import com.example.freelasdb.freelasdb.model.Solicitacao;
import com.example.freelasdb.freelasdb.service.SolicitacaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/solicitacoes")
public class SolicitacaoContoller {
    
    private final SolicitacaoService solicitacaoService;

    public SolicitacaoContoller(SolicitacaoService solicitationService) {
        this.solicitacaoService = solicitationService;
    }

    @PostMapping 
    @PreAuthorize("hasAnyRole('user', 'admin')")
    public ResponseEntity<String> createSolicitation(@RequestBody Solicitacao solicitacao) {
        solicitacaoService.createSolicitacao(solicitacao);
        return ResponseEntity.ok("Solicitação criada com sucesso");
    }

    @PutMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<String>updateStatus(@PathVariable Integer id, @RequestParam Solicitacao.Status status){
        solicitacaoService.updateStatus(id, status);
        return ResponseEntity.ok("Status atualizado com sucesso");
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<Void> deleteSolicitacao(@PathVariable Integer id){
        solicitacaoService.deleteSolicitacao(id);
        return ResponseEntity.noContent().build();
    }
   
}

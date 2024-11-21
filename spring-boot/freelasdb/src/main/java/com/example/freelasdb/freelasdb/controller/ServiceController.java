package com.example.freelasdb.freelasdb.controller;

import java.util.List;
import com.example.freelasdb.freelasdb.model.Servico;
import com.example.freelasdb.freelasdb.exception.ServicoNaoEncontradoException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.freelasdb.freelasdb.service.ServicoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/servicos")
public class ServiceController {

    private final ServicoService servicoService;

    public ServiceController(ServicoService servicoService) {
        this.servicoService = servicoService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('user', 'admin')")
    public ResponseEntity<String> cadastrarServico(@Valid @RequestBody Servico servico) {
        servicoService.cadastrarServico(servico);
        return ResponseEntity.ok("Serviço cadastrado com sucesso");
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('user', 'admin')")
    public ResponseEntity<List<Servico>> listarServicos() {
        return ResponseEntity.ok(servicoService.listarServicos());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<String> atualizarServico(@PathVariable Integer id, @Valid @RequestBody Servico servico) {
    try {
        servicoService.atualizarServico(id, servico);
        return ResponseEntity.ok("Serviço com ID " + id + " atualizado com sucesso.");
    } catch (ServicoNaoEncontradoException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
}

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<Void> excluirServico(@PathVariable Integer id) {
        servicoService.excluirServico(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/info")
    @PreAuthorize("hasAnyRole('user', 'admin')")
    public ResponseEntity<String> servicosHome(){
        return ResponseEntity.ok("Bem-vindo ao endpoint de servicos");
    }
}

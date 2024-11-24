package com.example.freelasdb.freelasdb.controller;

import com.example.freelasdb.freelasdb.model.Servico;
import com.example.freelasdb.freelasdb.model.User;
import com.example.freelasdb.freelasdb.exception.ServicoNaoEncontradoException;
import com.example.freelasdb.freelasdb.model.ServicoDTO;
import com.example.freelasdb.freelasdb.service.UserService;
import com.example.freelasdb.freelasdb.service.ServicoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;


@RestController
@RequestMapping("/api/servicos")
public class ServiceController {

    private final ServicoService servicoService;
    private final UserService userService;

    public ServiceController(ServicoService servicoService, UserService userService) {
        this.servicoService = servicoService;
        this.userService =userService;
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_USER', 'ROLE_ADMIN')")
    public ResponseEntity<String> cadastrarServico(@Valid @RequestBody ServicoDTO servicoDTO, @AuthenticationPrincipal UserDetails userDetails) {
        // Obtém o email do usuário autenticado
        String emailUsuario = userDetails.getUsername();

        // Busca o usuário pelo email
        User usuario = userService.buscarUsuarioPorEmail(emailUsuario);

        Servico servico = new Servico();
        servico.setDescricao(servicoDTO.getDescricao());
        servico.setCategoria(servicoDTO.getCategoria());
        servico.setDataDisponibilidade(servicoDTO.getDataDisponibilidade());
        servico.setUsuario(usuario); // Associa o usuário ao serviço




        servicoService.cadastrarServico(servico);
        return ResponseEntity.ok("Serviço cadastrado com sucesso");
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_USER', 'ROLE_ADMIN')")
    public ResponseEntity<List<Servico>> listarServicos() {
        return ResponseEntity.ok(servicoService.listarServicos());
    }

    
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<String> atualizarServico(@PathVariable Integer id, @Valid @RequestBody Servico servico) {

        System.out.println("Role ativa: " + SecurityContextHolder.getContext().getAuthentication().getAuthorities());
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) {
        throw new AccessDeniedException("Você não tem permissão para realizar esta operação.");
    }
    try {
        // Busca o serviço existente no banco de dados
        Servico servicoExistente = servicoService.buscarServicoPorId(id);
        
        // Atualiza os campos do serviço existente com os valores do JSON enviado
        servicoExistente.setDescricao(servico.getDescricao());
        servicoExistente.setCategoria(servico.getCategoria());
        servicoExistente.setDataDisponibilidade(servico.getDataDisponibilidade());

        // Atualiza o usuário relacionado, se necessário
        if (servico.getUsuario() != null && servico.getUsuario().getId() != 0) {
            User usuario = userService.buscarUsuarioPorId(servico.getUsuario().getId());
            servicoExistente.setUsuario(usuario);
        }

        // Salva as mudanças no banco de dados
        servicoService.atualizarServico(servicoExistente);

        return ResponseEntity.ok("Serviço com ID " + id + " atualizado com sucesso.");
    } catch (ServicoNaoEncontradoException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    } catch (RuntimeException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro ao atualizar o serviço: " + e.getMessage());
    }
}   

     @DeleteMapping("/{id}")
     @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> excluirServico(@PathVariable Integer id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) {
            throw new AccessDeniedException("Você não tem permissão para realizar esta operação.");
        }
        servicoService.excluirServico(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/info")
    public ResponseEntity<String> servicosHome() {
        return ResponseEntity.ok("Bem-vindo ao endpoint de servicos");
    }
}

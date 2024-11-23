package com.example.freelasdb.freelasdb;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import com.example.freelasdb.freelasdb.controller.ServiceController;
import com.example.freelasdb.freelasdb.service.ServicoService;
import com.example.freelasdb.freelasdb.service.UserService;
import com.example.freelasdb.freelasdb.util.JwtProvider;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ServiceController.class)
public class ServiceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ServicoService servicoService;

    @MockBean
    private UserService userService;

    @MockBean
    private JwtProvider jwtProvider; // Mock do JwtProvider

    @Test
    @WithMockUser(roles = {"USER"})
    public void listarServicos_DeveRetornar200() throws Exception {
        // Simula o comportamento do ServicoService
        Mockito.when(servicoService.listarServicos()).thenReturn(List.of());

        // Realiza o GET no endpoint e verifica o status HTTP
        mockMvc.perform(get("/api/servicos"))
               .andExpect(status().isOk());
    }
}

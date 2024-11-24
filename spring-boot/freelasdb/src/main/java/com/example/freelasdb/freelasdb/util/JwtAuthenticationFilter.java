package com.example.freelasdb.freelasdb.util;

import com.example.freelasdb.freelasdb.service.UserService;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtProvider jwtTokenProvider;
    private final UserService userService;

    public JwtAuthenticationFilter(JwtProvider jwtTokenProvider, UserService userService) {
        this.jwtTokenProvider = jwtTokenProvider;
        this.userService = userService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        String token = getJwtFromRequest(request);

        if (token != null && jwtTokenProvider.validateToken(token)) {
            String username = jwtTokenProvider.getUsernameFromJWT(token);

            try {
                UserDetails userDetails = userService.loadUserByUsername(username);

                System.out.println("Authorities: " + userDetails.getAuthorities());
                
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities()
                );
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // Atualiza o contexto de segurança
                SecurityContextHolder.getContext().setAuthentication(authentication);
                System.out.println("JWT Filter - Authorities do Usuário: " + userDetails.getAuthorities());
                System.out.println("JWT Filter - Role ativa no contexto: " + SecurityContextHolder.getContext().getAuthentication().getAuthorities());
            } catch (UsernameNotFoundException ex) {
                // Log da exceção para depuração
                System.err.println("Erro ao autenticar usuário: " + ex.getMessage());
            }
        }
        
        // Continua a execução do próximo filtro
        chain.doFilter(request, response);
    }

    private String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}

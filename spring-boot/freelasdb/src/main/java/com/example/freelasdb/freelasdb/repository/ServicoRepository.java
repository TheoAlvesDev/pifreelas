package com.example.freelasdb.freelasdb.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.freelasdb.freelasdb.model.Servico;

import com.example.freelasdb.freelasdb.model.User;


@Repository
public interface  ServicoRepository extends JpaRepository<Servico, Integer> {
        Optional<Servico> findByUsuario(User usuario);
    
} 

    


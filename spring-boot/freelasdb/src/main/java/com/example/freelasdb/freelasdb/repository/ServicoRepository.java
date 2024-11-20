package com.example.freelasdb.freelasdb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.freelasdb.freelasdb.model.Servico;

@Repository
public interface  ServicoRepository extends JpaRepository<Servico, Integer> {

    
} 

    


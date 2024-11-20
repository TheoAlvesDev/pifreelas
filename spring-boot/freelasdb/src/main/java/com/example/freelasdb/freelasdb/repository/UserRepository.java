package com.example.freelasdb.freelasdb.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.freelasdb.freelasdb.model.User;


public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}

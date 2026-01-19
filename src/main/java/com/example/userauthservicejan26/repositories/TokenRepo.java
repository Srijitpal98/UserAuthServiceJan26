package com.example.userauthservicejan26.repositories;

import com.example.userauthservicejan26.models.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TokenRepo extends JpaRepository<Token, Long> {
    @Override
    Token save(Token token);
}

package com.example.userauthservicejan26.repositories;

import com.example.userauthservicejan26.models.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.Optional;

@Repository
public interface TokenRepo extends JpaRepository<Token, Long> {
    @Override
    Token save(Token token);

    //select * from tokens where value = ? and expires_at > now()
    Optional<Token> findByValueAndExpiresAtAfter(String tokenValue, Date currentDate);
}

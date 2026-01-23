package com.example.userauthservicejan26.services;

import com.example.userauthservicejan26.exceptions.InvalidTokenException;
import com.example.userauthservicejan26.exceptions.PasswordMismatchException;
import com.example.userauthservicejan26.exceptions.UserAlreadyExistException;
import com.example.userauthservicejan26.exceptions.UserNotSignedupException;
import com.example.userauthservicejan26.models.Token;
import com.example.userauthservicejan26.models.User;
import com.example.userauthservicejan26.repositories.TokenRepo;
import com.example.userauthservicejan26.repositories.UserRepo;
import org.antlr.v4.runtime.misc.Pair;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.Optional;

@Service
public class AuthService implements IAuthService {

    @Autowired
    private UserRepo userRepo;

    //@Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    public AuthService(BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @Autowired
    private TokenRepo tokenRepo;

    public User signup(String name, String email,
                       String password, String phoneNumber) {
        Optional<User> userOptional = userRepo.findByEmailEquals(email);
        if (userOptional.isPresent()) {
            throw new UserAlreadyExistException("Please try login directly !!!");
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(bCryptPasswordEncoder.encode(password));
        user.setPhoneNumber(phoneNumber);
        return userRepo.save(user);
    }

    public Token login(String email,
                                    String password) {
        Optional<User> userOptional = userRepo.findByEmailEquals(email);
        if (userOptional.isEmpty()) {
            throw new UserNotSignedupException("Please try signup first !!!");
        }

        if (!bCryptPasswordEncoder.matches(password, userOptional.get().getPassword())) {
            throw new PasswordMismatchException("Wrong Password! Type correct password");
        }

        // Create a token and store it in tokens table
        Token token = new Token();
        token.setUser(userOptional.get());
        token.setValue(RandomStringUtils.randomAlphanumeric(128));
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 30);
        Date dateAfter30Days = cal.getTime();
        token.setExpiresAt(dateAfter30Days);

        return tokenRepo.save(token);
    }

    @Override
    public User validateToken(String tokenValue) {
        Optional<Token> tokenOptional = tokenRepo.findByValueAndExpiresAtAfter(tokenValue,
                new Date());
        if (tokenOptional.isEmpty()) {
            throw new InvalidTokenException("Invalid Token");
        }

        return tokenOptional.get().getUser();
    }
}

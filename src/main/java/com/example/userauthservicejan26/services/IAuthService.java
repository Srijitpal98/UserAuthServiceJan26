package com.example.userauthservicejan26.services;

import com.example.userauthservicejan26.models.Token;
import com.example.userauthservicejan26.models.User;

public interface IAuthService {
    User signup(String name, String email,
                       String password, String phoneNumber);

    Token login(String email,
                String password);

    User validateToken(String token);
}

package com.example.userauthservicejan26.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity

public class User extends BaseModel{
    private String name;
    private String email;
    private String password;
    private String phoneNumber;
    @ManyToMany(cascade = CascadeType.ALL)
    private List<Role> roles;
}

/*
1       m
user    role
m       1

=> m:m
 */
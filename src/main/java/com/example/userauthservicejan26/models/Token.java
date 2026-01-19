package com.example.userauthservicejan26.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
public class Token extends BaseModel{
    private String value;
    private Date expiresAt;
    @ManyToOne
    private User user;
}

/*
    Token --- User => M : 1
 */
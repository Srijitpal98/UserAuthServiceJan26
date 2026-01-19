package com.example.userauthservicejan26.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity

public class Role extends BaseModel{
    private String name;
    //If needed we can add list of permissions

}

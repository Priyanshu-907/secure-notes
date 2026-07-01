package com.example.secure_notes;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    public User(){}

    public User(String email,String password){
        this.email=email;
        this.password=password;
    }
    public void setId(long Id){
        this.id =Id;
    }
    public Long getId(){
        return id;
    }
    public void setEmail(String email){
        this.email=email;
    }
   public String getEmail(){
        return email;
   }
   public void setPassword(String password){
        this.password=password;
   }
   public String getPassword(){
        return password;
   }
}

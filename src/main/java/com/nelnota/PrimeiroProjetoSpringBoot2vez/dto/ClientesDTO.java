package com.nelnota.PrimeiroProjetoSpringBoot2vez.dto;

import org.springframework.beans.BeanUtils;

import com.nelnota.PrimeiroProjetoSpringBoot2vez.entity.ClientesEntity;

import jakarta.persistence.Column;

public class ClientesDTO {
         
    private Long id;

    private String nome;
  
    private String email;

    private String password;

    private String telemovel;
    
    public ClientesDTO() {
    }

    public ClientesDTO(ClientesEntity clientes){
        BeanUtils.copyProperties(clientes, this);
    }
     

    public ClientesDTO(Long id, String nome, String email, String password, String telemovel) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.password = password;
        this.telemovel = telemovel;
    }

    

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelemovel() {
        return telemovel;
    }

    public void setTelemovel(String telemovel) {
        this.telemovel = telemovel;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
}
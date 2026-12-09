package com.becca.gymlog.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity //"Esta classe representa uma tabela"
@Table(name = "usuario")
public class Usuario {

    @Id //chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY)//o banco gera o id (BIGSERIAL)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 150, unique = true)
    private String email;

    @Column(name = "senha_hash", nullable = false, length = 255)
    private String senha;

    @Column(nullable = false)
    private LocalDateTime criadoEm;

    protected Usuario(){}

    public Usuario(String nome, String email, String senha){
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public Long getId() {return id;}
    public String getNome() {return nome;}
    public String getSenha() {return senha;}
    public String getEmail() {return email;}
    public LocalDateTime getCriadoEm(){return criadoEm;}

    public void setNome(String nome) {this.nome = nome;}
    public void setEmail(String email) {this.email = email;}
    public void setSenha(String senha) {this.senha = senha;}

    @PrePersist
    private void antesDeSalvar(){
        this.criadoEm = LocalDateTime.now();
    }
}

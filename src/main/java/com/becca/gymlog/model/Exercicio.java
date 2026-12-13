package com.becca.gymlog.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "exercicio")
public class Exercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 150, message = "O nome pode ter no máximo 150 caracteres")
    @Column(nullable = false, length = 150)
    private String nome;

    @NotBlank(message = "Informar qual é o grupo muscular é obrigatório")
    @Size(max = 50, message = "O grupo informado pode ter no máximo 50 caracteres")
    @Column(name = "grupo_muscular", nullable = false, length = 50)
    private String grupoMuscular;

    @Column(length = 50)
    private String equipamento;

    @Column(name = "url_imagem",length = 500)
    private String urlImagem;

    @Column(columnDefinition = "TEXT")
    private String instrucoes;

    @Column(name = "id_externo", length = 50, unique = true)
    private String idExterno;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    protected Exercicio(){}

    public Exercicio(String nome, String grupoMuscular){
        this.nome = nome;
        this.grupoMuscular = grupoMuscular;
    }

    public Long getId() {return id;}
    public String getNome() {return nome;}
    public String getGrupoMuscular(){return grupoMuscular;}
    public String getEquipamento() {return equipamento;}
    public String getUrlImagem() {return urlImagem;}
    public String getInstrucoes() {return instrucoes;}
    public String getIdExterno() {return idExterno;}
    public Usuario getUsuario() {return usuario;}

    public void setNome(String nome) {this.nome = nome;}
    public void setGrupoMuscular(String grupoMuscular) {this.grupoMuscular = grupoMuscular;}
    public void setEquipamento(String equipamento) {this.equipamento = equipamento;}
    public void setUrlImagem(String urlImagem) {this.urlImagem = urlImagem;}
    public void setInstrucoes(String instrucoes) {this.instrucoes = instrucoes;}
    public void setIdExterno(String idExterno) {this.idExterno = idExterno;}
    public void setUsuario(Usuario usuario) {this.usuario = usuario;}
}

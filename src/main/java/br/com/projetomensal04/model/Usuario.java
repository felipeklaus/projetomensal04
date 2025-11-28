package br.com.projetomensal04.model;

public class Usuario {

    private Integer id;
    private String nome;
    private String senha;
    private String status;

    public Usuario() {
    }

    public Usuario(Integer id, String nome, String senha, String status) {
        this.id = id;
        this.nome = nome;
        this.senha = senha;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

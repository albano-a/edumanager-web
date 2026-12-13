package com.albano.edumanager.modelo;

import java.time.LocalDate;

public class Professor {
    private int id;
    private String nome;
    private String especialidade;
    private String email;
    private String telefone;
    private LocalDate dataAdmissao;

    public Professor() {
    }

    public Professor(int id, String nome, String especialidade, String email, String telefone, LocalDate dataAdmissao) {
        this.id = id;
        this.nome = nome;
        this.especialidade = especialidade;
        this.email = email;
        this.telefone = telefone;
        this.dataAdmissao = dataAdmissao;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public LocalDate getDataAdmissao() { return dataAdmissao; }
    public void setDataAdmissao(LocalDate dataAdmissao) { this.dataAdmissao = dataAdmissao; }

    @Override
    public String toString() {
        return "Prof. " + nome + " (" + especialidade + ")";
    }
}

package com.albano.edumanager.modelo;

import java.time.LocalDate;

public class Aluno {
    private int id;
    private String nome;
    private String email;
    private LocalDate dataNascimento;
    private LocalDate dataMatricula;
    private String cpf;
    private String telefone;
    private Turma turma;

    public Aluno() {
    }

    public Aluno(int id, String nome, String email, LocalDate dataNascimento, LocalDate dataMatricula,
            String cpf, String telefone, Turma turma) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.dataNascimento = dataNascimento;
        this.dataMatricula = dataMatricula;
        this.cpf = cpf;
        this.telefone = telefone;
        this.turma = turma;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }
    public LocalDate getDataMatricula() { return dataMatricula; }
    public void setDataMatricula(LocalDate dataMatricula) { this.dataMatricula = dataMatricula; }
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public Turma getTurma() { return turma; }
    public void setTurma(Turma turma) { this.turma = turma; }

    @Override
    public String toString() {
        return nome;
    }
}

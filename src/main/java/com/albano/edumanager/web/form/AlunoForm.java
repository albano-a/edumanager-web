package com.albano.edumanager.web.form;

import com.albano.edumanager.modelo.Aluno;
import com.albano.edumanager.modelo.Turma;

public class AlunoForm {
    private int id;
    private String nome;
    private String dataNascimento;
    private String idTurma;
    private String cpf;
    private String telefone;

    public static AlunoForm de(Aluno a) {
        AlunoForm f = new AlunoForm();
        f.id = a.getId();
        f.nome = a.getNome();
        f.dataNascimento = Conversor.texto(a.getDataNascimento());
        f.idTurma = String.valueOf(a.getTurma().getId());
        f.cpf = a.getCpf();
        f.telefone = a.getTelefone();
        return f;
    }

    public Aluno paraAluno() {
        Aluno a = new Aluno();
        a.setId(id);
        a.setNome(nome);
        a.setDataNascimento(Conversor.data(dataNascimento, "Data de nascimento"));
        a.setTurma(new Turma(Conversor.inteiro(idTurma, "Turma"), null, 0));
        a.setCpf(cpf);
        a.setTelefone(telefone);
        return a;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }
    public String getIdTurma() { return idTurma; }
    public void setIdTurma(String idTurma) { this.idTurma = idTurma; }
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
}

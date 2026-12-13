package com.albano.edumanager.web.form;

public class NotaForm {
    private String idAluno;
    private String idDisciplina;
    private String bimestre;
    private String valor;

    public int alunoId() {
        return Conversor.inteiro(idAluno, "Aluno");
    }

    public int disciplinaId() {
        return Conversor.inteiro(idDisciplina, "Disciplina");
    }

    public int bimestreNum() {
        return Conversor.inteiro(bimestre, "Bimestre");
    }

    public double valorNum() {
        return Conversor.decimal(valor, "Nota");
    }

    public String getIdAluno() { return idAluno; }
    public void setIdAluno(String idAluno) { this.idAluno = idAluno; }
    public String getIdDisciplina() { return idDisciplina; }
    public void setIdDisciplina(String idDisciplina) { this.idDisciplina = idDisciplina; }
    public String getBimestre() { return bimestre; }
    public void setBimestre(String bimestre) { this.bimestre = bimestre; }
    public String getValor() { return valor; }
    public void setValor(String valor) { this.valor = valor; }
}

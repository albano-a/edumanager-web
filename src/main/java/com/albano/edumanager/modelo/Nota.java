package com.albano.edumanager.modelo;

public class Nota {
    private int id;
    private int idAluno;
    private Disciplina disciplina;
    private int bimestre;
    private double valor;

    public Nota() {
    }

    public Nota(int id, int idAluno, Disciplina disciplina, int bimestre, double valor) {
        this.id = id;
        this.idAluno = idAluno;
        this.disciplina = disciplina;
        this.bimestre = bimestre;
        this.valor = valor;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdAluno() { return idAluno; }
    public void setIdAluno(int idAluno) { this.idAluno = idAluno; }
    public Disciplina getDisciplina() { return disciplina; }
    public void setDisciplina(Disciplina disciplina) { this.disciplina = disciplina; }
    public int getBimestre() { return bimestre; }
    public void setBimestre(int bimestre) { this.bimestre = bimestre; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    @Override
    public String toString() {
        String nd = disciplina == null ? "?" : disciplina.getNome();
        return nd + " | Bim " + bimestre + " | Nota: " + valor;
    }
}

package com.albano.edumanager.web.form;

import com.albano.edumanager.modelo.Disciplina;
import com.albano.edumanager.modelo.Professor;

public class DisciplinaForm {
    private int id;
    private String nome;
    private String idProfessor;
    private String cargaHoraria;

    public static DisciplinaForm de(Disciplina d) {
        DisciplinaForm f = new DisciplinaForm();
        f.id = d.getId();
        f.nome = d.getNome();
        f.idProfessor = String.valueOf(d.getProfessor().getId());
        f.cargaHoraria = String.valueOf(d.getCargaHoraria());
        return f;
    }

    public Disciplina paraDisciplina() {
        Disciplina d = new Disciplina();
        d.setId(id);
        d.setNome(nome);
        d.setCargaHoraria(Conversor.inteiro(cargaHoraria, "Carga horária"));
        d.setProfessor(new Professor(Conversor.inteiro(idProfessor, "Professor"), null, null, null, null, null));
        return d;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getIdProfessor() { return idProfessor; }
    public void setIdProfessor(String idProfessor) { this.idProfessor = idProfessor; }
    public String getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(String cargaHoraria) { this.cargaHoraria = cargaHoraria; }
}

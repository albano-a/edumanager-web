package com.albano.edumanager.web.form;

import com.albano.edumanager.modelo.Professor;

public class ProfessorForm {
    private int id;
    private String nome;
    private String especialidade;
    private String telefone;
    private String dataAdmissao;

    public static ProfessorForm de(Professor p) {
        ProfessorForm f = new ProfessorForm();
        f.id = p.getId();
        f.nome = p.getNome();
        f.especialidade = p.getEspecialidade();
        f.telefone = p.getTelefone();
        f.dataAdmissao = Conversor.texto(p.getDataAdmissao());
        return f;
    }

    public Professor paraProfessor() {
        Professor p = new Professor();
        p.setId(id);
        p.setNome(nome);
        p.setEspecialidade(especialidade);
        p.setTelefone(telefone);
        p.setDataAdmissao(Conversor.data(dataAdmissao, "Data de admissão"));
        return p;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getDataAdmissao() { return dataAdmissao; }
    public void setDataAdmissao(String dataAdmissao) { this.dataAdmissao = dataAdmissao; }
}

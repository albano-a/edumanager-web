package com.albano.edumanager.servico;

import com.albano.edumanager.modelo.Aluno;
import com.albano.edumanager.repositorio.AlunoRepositorio;
import com.albano.edumanager.repositorio.DisciplinaRepositorio;
import com.albano.edumanager.repositorio.ProfessorRepositorio;
import com.albano.edumanager.repositorio.TurmaRepositorio;
import java.util.List;

public class PainelServico {
    private final AlunoRepositorio ar;
    private final ProfessorRepositorio pr;
    private final DisciplinaRepositorio dr;
    private final TurmaRepositorio tr;

    public PainelServico(AlunoRepositorio ar, ProfessorRepositorio pr, DisciplinaRepositorio dr, TurmaRepositorio tr) {
        this.ar = ar;
        this.pr = pr;
        this.dr = dr;
        this.tr = tr;
    }

    public Totais totais() {
        return new Totais(ar.contar(), pr.contar(), dr.contar(), tr.contar());
    }

    public List<Aluno> ultimosAlunos() {
        return ar.ultimosMatriculados(10);
    }
}

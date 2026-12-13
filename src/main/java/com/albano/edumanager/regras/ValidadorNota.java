package com.albano.edumanager.regras;

import com.albano.edumanager.modelo.Nota;
import java.util.ArrayList;
import java.util.List;

public class ValidadorNota implements Validador<Nota> {

    @Override
    public List<String> validar(Nota n) {
        List<String> e = new ArrayList<>();
        if (n.getIdAluno() <= 0) {
            e.add("Aluno é obrigatório.");
        }
        if (n.getDisciplina() == null || n.getDisciplina().getId() <= 0) {
            e.add("Disciplina é obrigatória.");
        }
        if (n.getBimestre() < RegrasAcademicas.BIMESTRE_MIN || n.getBimestre() > RegrasAcademicas.BIMESTRE_MAX) {
            e.add("Bimestre deve estar entre 1 e 4.");
        }
        if (Double.isNaN(n.getValor()) || n.getValor() < RegrasAcademicas.NOTA_MIN
                || n.getValor() > RegrasAcademicas.NOTA_MAX) {
            e.add("Nota deve estar entre 0 e 10.");
        }
        return e;
    }
}

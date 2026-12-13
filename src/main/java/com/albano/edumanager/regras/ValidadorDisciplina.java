package com.albano.edumanager.regras;

import com.albano.edumanager.modelo.Disciplina;
import java.util.ArrayList;
import java.util.List;

public class ValidadorDisciplina implements Validador<Disciplina> {

    @Override
    public List<String> validar(Disciplina d) {
        List<String> e = new ArrayList<>();
        if (d.getNome() == null || d.getNome().isBlank()) {
            e.add("Nome é obrigatório.");
        }
        if (d.getCargaHoraria() <= 0) {
            e.add("Carga horária deve ser maior que zero.");
        }
        if (d.getProfessor() == null || d.getProfessor().getId() <= 0) {
            e.add("Professor é obrigatório.");
        }
        return e;
    }
}

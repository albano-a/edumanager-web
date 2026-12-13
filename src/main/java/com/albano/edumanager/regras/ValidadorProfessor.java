package com.albano.edumanager.regras;

import com.albano.edumanager.modelo.Professor;
import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ValidadorProfessor implements Validador<Professor> {
    private final Clock rl;

    public ValidadorProfessor(Clock rl) {
        this.rl = rl;
    }

    @Override
    public List<String> validar(Professor p) {
        List<String> e = new ArrayList<>();
        if (p.getNome() == null || p.getNome().isBlank()) {
            e.add("Nome é obrigatório.");
        }
        if (p.getEspecialidade() == null || p.getEspecialidade().isBlank()) {
            e.add("Especialidade é obrigatória.");
        }
        if (p.getTelefone() != null && !p.getTelefone().isEmpty() && !FormatosBr.telefoneValido(p.getTelefone())) {
            e.add("Telefone deve ter 10 ou 11 dígitos.");
        }
        if (p.getDataAdmissao() != null && p.getDataAdmissao().isAfter(LocalDate.now(rl))) {
            e.add("Data de admissão não pode estar no futuro.");
        }
        return e;
    }
}

package com.albano.edumanager.regras;

import com.albano.edumanager.modelo.Aluno;
import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ValidadorAluno implements Validador<Aluno> {
    private final Clock rl;

    public ValidadorAluno(Clock rl) {
        this.rl = rl;
    }

    @Override
    public List<String> validar(Aluno a) {
        List<String> e = new ArrayList<>();
        if (a.getNome() == null || a.getNome().isBlank()) {
            e.add("Nome é obrigatório.");
        } else if (a.getNome().trim().length() < 3) {
            e.add("Nome deve ter ao menos 3 caracteres.");
        }
        LocalDate dn = a.getDataNascimento();
        if (dn == null) {
            e.add("Data de nascimento é obrigatória.");
        } else if (dn.isAfter(LocalDate.now(rl))) {
            e.add("Data de nascimento não pode estar no futuro.");
        } else if (dn.getYear() < 1900) {
            e.add("Data de nascimento inválida.");
        }
        if (a.getTurma() == null || a.getTurma().getId() <= 0) {
            e.add("Turma é obrigatória.");
        }
        if (a.getCpf() != null && !a.getCpf().isEmpty() && !FormatosBr.cpfValido(a.getCpf())) {
            e.add("CPF deve ter 11 dígitos.");
        }
        if (a.getTelefone() != null && !a.getTelefone().isEmpty() && !FormatosBr.telefoneValido(a.getTelefone())) {
            e.add("Telefone deve ter 10 ou 11 dígitos.");
        }
        return e;
    }
}

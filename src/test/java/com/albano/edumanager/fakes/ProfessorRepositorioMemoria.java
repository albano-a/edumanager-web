package com.albano.edumanager.fakes;

import com.albano.edumanager.modelo.Professor;
import com.albano.edumanager.repositorio.ProfessorRepositorio;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ProfessorRepositorioMemoria implements ProfessorRepositorio {
    private final List<Professor> ps = new ArrayList<>();
    private int seq = 1;

    @Override
    public int inserir(Professor p) {
        p.setId(seq++);
        ps.add(p);
        return p.getId();
    }

    @Override
    public Optional<Professor> buscarPorId(int id) {
        return ps.stream().filter(p -> p.getId() == id).findFirst();
    }

    @Override
    public List<Professor> listarTodos() {
        return ps.stream().sorted(Comparator.comparing(Professor::getNome)).toList();
    }

    @Override
    public boolean atualizar(Professor p) {
        return buscarPorId(p.getId()).map(x -> {
            ps.set(ps.indexOf(x), p);
            return true;
        }).orElse(false);
    }

    @Override
    public boolean excluir(int id) {
        return ps.removeIf(p -> p.getId() == id);
    }

    @Override
    public int contar() {
        return ps.size();
    }

    @Override
    public boolean existeEmail(String email, int ignorarId) {
        return ps.stream().anyMatch(p -> email.equals(p.getEmail()) && p.getId() != ignorarId);
    }
}

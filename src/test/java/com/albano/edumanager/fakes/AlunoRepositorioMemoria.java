package com.albano.edumanager.fakes;

import com.albano.edumanager.modelo.Aluno;
import com.albano.edumanager.repositorio.AlunoRepositorio;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class AlunoRepositorioMemoria implements AlunoRepositorio {
    private final List<Aluno> as = new ArrayList<>();
    private int seq = 1;

    @Override
    public int inserir(Aluno a) {
        a.setId(seq++);
        as.add(a);
        return a.getId();
    }

    @Override
    public Optional<Aluno> buscarPorId(int id) {
        return as.stream().filter(a -> a.getId() == id).findFirst();
    }

    @Override
    public List<Aluno> listarTodos() {
        return as.stream().sorted(Comparator.comparing(Aluno::getNome)).toList();
    }

    @Override
    public List<Aluno> listarPorTurma(int idTurma) {
        return as.stream().filter(a -> a.getTurma().getId() == idTurma).toList();
    }

    @Override
    public List<Aluno> ultimosMatriculados(int limite) {
        return as.stream().sorted(Comparator.comparing(Aluno::getDataMatricula).reversed()).limit(limite).toList();
    }

    @Override
    public boolean atualizar(Aluno a) {
        return buscarPorId(a.getId()).map(x -> {
            as.set(as.indexOf(x), a);
            return true;
        }).orElse(false);
    }

    @Override
    public boolean excluir(int id) {
        return as.removeIf(a -> a.getId() == id);
    }

    @Override
    public int contar() {
        return as.size();
    }

    @Override
    public boolean existeCpf(String cpf, int ignorarId) {
        return as.stream().anyMatch(a -> cpf.equals(a.getCpf()) && a.getId() != ignorarId);
    }

    @Override
    public boolean existeEmail(String email, int ignorarId) {
        return as.stream().anyMatch(a -> email.equals(a.getEmail()) && a.getId() != ignorarId);
    }
}

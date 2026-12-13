package com.albano.edumanager.fakes;

import com.albano.edumanager.modelo.Disciplina;
import com.albano.edumanager.repositorio.DisciplinaRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DisciplinaRepositorioMemoria implements DisciplinaRepositorio {
    private final List<Disciplina> ds = new ArrayList<>();
    private int seq = 1;

    public DisciplinaRepositorioMemoria com(Disciplina d) {
        ds.add(d);
        return this;
    }

    @Override
    public int inserir(Disciplina d) {
        d.setId(seq++);
        ds.add(d);
        return d.getId();
    }

    @Override
    public Optional<Disciplina> buscarPorId(int id) {
        return ds.stream().filter(d -> d.getId() == id).findFirst();
    }

    @Override
    public List<Disciplina> listarTodas() {
        return List.copyOf(ds);
    }

    @Override
    public boolean atualizar(Disciplina d) {
        return buscarPorId(d.getId()).map(x -> {
            ds.set(ds.indexOf(x), d);
            return true;
        }).orElse(false);
    }

    @Override
    public boolean excluir(int id) {
        return ds.removeIf(d -> d.getId() == id);
    }

    @Override
    public int contar() {
        return ds.size();
    }
}

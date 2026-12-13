package com.albano.edumanager.fakes;

import com.albano.edumanager.modelo.Turma;
import com.albano.edumanager.repositorio.TurmaRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TurmaRepositorioMemoria implements TurmaRepositorio {
    private final List<Turma> ts = new ArrayList<>();

    public TurmaRepositorioMemoria com(Turma t) {
        ts.add(t);
        return this;
    }

    @Override
    public Optional<Turma> buscarPorId(int id) {
        return ts.stream().filter(t -> t.getId() == id).findFirst();
    }

    @Override
    public List<Turma> listarTodas() {
        return List.copyOf(ts);
    }

    @Override
    public int contar() {
        return ts.size();
    }
}

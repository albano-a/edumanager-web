package com.albano.edumanager.servico;

import com.albano.edumanager.modelo.Turma;
import com.albano.edumanager.repositorio.TurmaRepositorio;
import java.util.List;
import java.util.Optional;

public class TurmaServico {
    private final TurmaRepositorio tr;

    public TurmaServico(TurmaRepositorio tr) {
        this.tr = tr;
    }

    public List<Turma> listar() {
        return tr.listarTodas();
    }

    public Optional<Turma> buscar(int id) {
        return tr.buscarPorId(id);
    }
}

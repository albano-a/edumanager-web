package com.albano.edumanager.repositorio;

import com.albano.edumanager.modelo.Turma;
import java.util.List;
import java.util.Optional;

public interface TurmaRepositorio {
    Optional<Turma> buscarPorId(int id);

    List<Turma> listarTodas();

    int contar();
}

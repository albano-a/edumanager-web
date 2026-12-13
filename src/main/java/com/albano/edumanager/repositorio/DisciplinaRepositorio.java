package com.albano.edumanager.repositorio;

import com.albano.edumanager.modelo.Disciplina;
import java.util.List;
import java.util.Optional;

public interface DisciplinaRepositorio {
    int inserir(Disciplina d);

    Optional<Disciplina> buscarPorId(int id);

    List<Disciplina> listarTodas();

    boolean atualizar(Disciplina d);

    boolean excluir(int id);

    int contar();
}

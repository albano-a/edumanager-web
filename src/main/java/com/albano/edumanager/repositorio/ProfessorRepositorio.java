package com.albano.edumanager.repositorio;

import com.albano.edumanager.modelo.Professor;
import java.util.List;
import java.util.Optional;

public interface ProfessorRepositorio {
    int inserir(Professor p);

    Optional<Professor> buscarPorId(int id);

    List<Professor> listarTodos();

    boolean atualizar(Professor p);

    boolean excluir(int id);

    int contar();

    boolean existeEmail(String email, int ignorarId);
}

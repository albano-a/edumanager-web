package com.albano.edumanager.repositorio;

import com.albano.edumanager.modelo.Aluno;
import java.util.List;
import java.util.Optional;

public interface AlunoRepositorio {
    int inserir(Aluno a);

    Optional<Aluno> buscarPorId(int id);

    List<Aluno> listarTodos();

    List<Aluno> listarPorTurma(int idTurma);

    List<Aluno> ultimosMatriculados(int limite);

    boolean atualizar(Aluno a);

    boolean excluir(int id);

    int contar();

    boolean existeCpf(String cpf, int ignorarId);

    boolean existeEmail(String email, int ignorarId);
}

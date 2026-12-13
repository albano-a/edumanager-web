package com.albano.edumanager.repositorio;

import com.albano.edumanager.modelo.Nota;
import java.util.List;

public interface NotaRepositorio {
    int inserir(Nota n);

    List<Nota> listarPorAluno(int idAluno);

    boolean excluir(int id);

    boolean existe(int idAluno, int idDisciplina, int bimestre);

    List<MediaAluno> mediasPorAluno();
}

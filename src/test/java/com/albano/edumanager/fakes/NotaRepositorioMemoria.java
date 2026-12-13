package com.albano.edumanager.fakes;

import com.albano.edumanager.modelo.Nota;
import com.albano.edumanager.repositorio.MediaAluno;
import com.albano.edumanager.repositorio.NotaRepositorio;
import java.util.ArrayList;
import java.util.List;

public class NotaRepositorioMemoria implements NotaRepositorio {
    private final List<Nota> ns = new ArrayList<>();
    private int seq = 1;

    @Override
    public int inserir(Nota n) {
        n.setId(seq++);
        ns.add(n);
        return n.getId();
    }

    @Override
    public List<Nota> listarPorAluno(int idAluno) {
        return ns.stream().filter(n -> n.getIdAluno() == idAluno).toList();
    }

    @Override
    public boolean excluir(int id) {
        return ns.removeIf(n -> n.getId() == id);
    }

    @Override
    public boolean existe(int idAluno, int idDisciplina, int bimestre) {
        return ns.stream().anyMatch(n -> n.getIdAluno() == idAluno && n.getDisciplina().getId() == idDisciplina
                && n.getBimestre() == bimestre);
    }

    @Override
    public List<MediaAluno> mediasPorAluno() {
        return ns.stream().map(Nota::getIdAluno).distinct().map(id -> {
            double m = listarPorAluno(id).stream().mapToDouble(Nota::getValor).average().orElse(0);
            return new MediaAluno(id, "Aluno " + id, m);
        }).toList();
    }
}

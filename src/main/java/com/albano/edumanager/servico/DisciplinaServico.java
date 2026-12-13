package com.albano.edumanager.servico;

import com.albano.edumanager.modelo.Disciplina;
import com.albano.edumanager.modelo.Professor;
import com.albano.edumanager.regras.ValidacaoException;
import com.albano.edumanager.regras.Validador;
import com.albano.edumanager.repositorio.DisciplinaRepositorio;
import com.albano.edumanager.repositorio.ProfessorRepositorio;
import java.util.List;
import java.util.Optional;

public class DisciplinaServico {
    private final DisciplinaRepositorio dr;
    private final ProfessorRepositorio pr;
    private final Validador<Disciplina> vl;

    public DisciplinaServico(DisciplinaRepositorio dr, ProfessorRepositorio pr, Validador<Disciplina> vl) {
        this.dr = dr;
        this.pr = pr;
        this.vl = vl;
    }

    public int cadastrar(Disciplina d) {
        preparar(d);
        return dr.inserir(d);
    }

    public void atualizar(Disciplina d) {
        preparar(d);
        if (!dr.atualizar(d)) {
            throw new ValidacaoException("Disciplina não encontrada.");
        }
    }

    public void excluir(int id) {
        if (!dr.excluir(id)) {
            throw new ValidacaoException("Disciplina não encontrada.");
        }
    }

    public Optional<Disciplina> buscar(int id) {
        return dr.buscarPorId(id);
    }

    public List<Disciplina> listar() {
        return dr.listarTodas();
    }

    private void preparar(Disciplina d) {
        if (d.getNome() != null) {
            d.setNome(d.getNome().trim());
        }
        vl.exigir(d);
        Professor p = pr.buscarPorId(d.getProfessor().getId())
                .orElseThrow(() -> new ValidacaoException("Professor não encontrado."));
        d.setProfessor(p);
    }
}

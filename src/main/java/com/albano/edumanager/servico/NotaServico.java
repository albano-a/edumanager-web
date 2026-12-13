package com.albano.edumanager.servico;

import com.albano.edumanager.modelo.Disciplina;
import com.albano.edumanager.modelo.Nota;
import com.albano.edumanager.regras.CalculadoraDesempenho;
import com.albano.edumanager.regras.ValidacaoException;
import com.albano.edumanager.regras.Validador;
import com.albano.edumanager.repositorio.AlunoRepositorio;
import com.albano.edumanager.repositorio.DisciplinaRepositorio;
import com.albano.edumanager.repositorio.NotaRepositorio;
import java.util.List;

public class NotaServico {
    private final NotaRepositorio nr;
    private final AlunoRepositorio ar;
    private final DisciplinaRepositorio dr;
    private final Validador<Nota> vl;
    private final CalculadoraDesempenho cd;

    public NotaServico(NotaRepositorio nr, AlunoRepositorio ar, DisciplinaRepositorio dr, Validador<Nota> vl,
            CalculadoraDesempenho cd) {
        this.nr = nr;
        this.ar = ar;
        this.dr = dr;
        this.vl = vl;
        this.cd = cd;
    }

    public int lancar(int idAluno, int idDisciplina, int bimestre, double valor) {
        Nota n = new Nota(0, idAluno, new Disciplina(idDisciplina, null, 0, null), bimestre, valor);
        vl.exigir(n);
        if (ar.buscarPorId(idAluno).isEmpty()) {
            throw new ValidacaoException("Aluno não encontrado.");
        }
        Disciplina d = dr.buscarPorId(idDisciplina)
                .orElseThrow(() -> new ValidacaoException("Disciplina não encontrada."));
        n.setDisciplina(d);
        if (nr.existe(idAluno, idDisciplina, bimestre)) {
            throw new ValidacaoException("Já existe nota lançada para este aluno, disciplina e bimestre.");
        }
        return nr.inserir(n);
    }

    public List<Nota> listarPorAluno(int idAluno) {
        return nr.listarPorAluno(idAluno);
    }

    public void excluir(int id) {
        if (!nr.excluir(id)) {
            throw new ValidacaoException("Nota não encontrada.");
        }
    }

    public ResumoNotas resumo(int idAluno) {
        List<Nota> ns = nr.listarPorAluno(idAluno);
        double m = cd.mediaNotas(ns);
        return new ResumoNotas(ns, m, cd.classificar(m));
    }

    public double mediaDoAluno(int idAluno) {
        return cd.mediaNotas(nr.listarPorAluno(idAluno));
    }
}

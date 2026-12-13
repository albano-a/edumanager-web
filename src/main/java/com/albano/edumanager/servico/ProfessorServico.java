package com.albano.edumanager.servico;

import com.albano.edumanager.modelo.Professor;
import com.albano.edumanager.regras.GeradorEmail;
import com.albano.edumanager.regras.ValidacaoException;
import com.albano.edumanager.regras.Validador;
import com.albano.edumanager.repositorio.ProfessorRepositorio;
import java.util.List;
import java.util.Optional;

public class ProfessorServico {
    private final ProfessorRepositorio pr;
    private final Validador<Professor> vl;
    private final GeradorEmail ge;

    public ProfessorServico(ProfessorRepositorio pr, Validador<Professor> vl, GeradorEmail ge) {
        this.pr = pr;
        this.vl = vl;
        this.ge = ge;
    }

    public int cadastrar(Professor p) {
        preparar(p, 0);
        return pr.inserir(p);
    }

    public void atualizar(Professor p) {
        preparar(p, p.getId());
        if (!pr.atualizar(p)) {
            throw new ValidacaoException("Professor não encontrado.");
        }
    }

    public void excluir(int id) {
        if (!pr.excluir(id)) {
            throw new ValidacaoException("Professor não encontrado.");
        }
    }

    public Optional<Professor> buscar(int id) {
        return pr.buscarPorId(id);
    }

    public List<Professor> listar() {
        return pr.listarTodos();
    }

    private void preparar(Professor p, int idAtual) {
        if (p.getNome() != null) {
            p.setNome(p.getNome().trim());
        }
        if (p.getTelefone() != null && p.getTelefone().isBlank()) {
            p.setTelefone(null);
        }
        vl.exigir(p);
        String base = ge.paraProfessor(p.getNome());
        String e = base;
        int n = 2;
        while (pr.existeEmail(e, idAtual)) {
            e = ge.comSufixo(base, n++);
        }
        p.setEmail(e);
    }
}

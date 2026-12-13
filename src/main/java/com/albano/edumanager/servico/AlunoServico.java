package com.albano.edumanager.servico;

import com.albano.edumanager.modelo.Aluno;
import com.albano.edumanager.modelo.Turma;
import com.albano.edumanager.regras.GeradorEmail;
import com.albano.edumanager.regras.ValidacaoException;
import com.albano.edumanager.regras.Validador;
import com.albano.edumanager.repositorio.AlunoRepositorio;
import com.albano.edumanager.repositorio.TurmaRepositorio;
import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class AlunoServico {
    private final AlunoRepositorio ar;
    private final TurmaRepositorio tr;
    private final Validador<Aluno> vl;
    private final GeradorEmail ge;
    private final Clock rl;

    public AlunoServico(AlunoRepositorio ar, TurmaRepositorio tr, Validador<Aluno> vl, GeradorEmail ge, Clock rl) {
        this.ar = ar;
        this.tr = tr;
        this.vl = vl;
        this.ge = ge;
        this.rl = rl;
    }

    public int cadastrar(Aluno a) {
        preparar(a, 0);
        if (a.getDataMatricula() == null) {
            a.setDataMatricula(LocalDate.now(rl));
        }
        return ar.inserir(a);
    }

    public void atualizar(Aluno a) {
        preparar(a, a.getId());
        if (!ar.atualizar(a)) {
            throw new ValidacaoException("Aluno não encontrado.");
        }
    }

    public void excluir(int id) {
        if (!ar.excluir(id)) {
            throw new ValidacaoException("Aluno não encontrado.");
        }
    }

    public Optional<Aluno> buscar(int id) {
        return ar.buscarPorId(id);
    }

    public List<Aluno> listar() {
        return ar.listarTodos();
    }

    public List<Aluno> listarPorTurma(int idTurma) {
        return ar.listarPorTurma(idTurma);
    }

    public List<Aluno> ultimos(int n) {
        return ar.ultimosMatriculados(n);
    }

    private void preparar(Aluno a, int idAtual) {
        normalizar(a);
        vl.exigir(a);
        Turma t = tr.buscarPorId(a.getTurma().getId())
                .orElseThrow(() -> new ValidacaoException("Turma não encontrada."));
        a.setTurma(t);
        if (a.getCpf() != null && ar.existeCpf(a.getCpf(), idAtual)) {
            throw new ValidacaoException("CPF já cadastrado.");
        }
        a.setEmail(emailLivre(a.getNome(), idAtual));
    }

    private void normalizar(Aluno a) {
        if (a.getNome() != null) {
            a.setNome(a.getNome().trim());
        }
        a.setCpf(vazioParaNulo(a.getCpf()));
        a.setTelefone(vazioParaNulo(a.getTelefone()));
    }

    private String vazioParaNulo(String s) {
        return s == null || s.isBlank() ? null : s.trim();
    }

    private String emailLivre(String nome, int idAtual) {
        String base = ge.paraAluno(nome);
        String e = base;
        int n = 2;
        while (ar.existeEmail(e, idAtual)) {
            e = ge.comSufixo(base, n++);
        }
        return e;
    }
}

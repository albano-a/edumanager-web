package com.albano.edumanager.servico;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.albano.edumanager.fakes.AlunoRepositorioMemoria;
import com.albano.edumanager.fakes.DisciplinaRepositorioMemoria;
import com.albano.edumanager.fakes.NotaRepositorioMemoria;
import com.albano.edumanager.modelo.Aluno;
import com.albano.edumanager.modelo.Disciplina;
import com.albano.edumanager.modelo.Turma;
import com.albano.edumanager.regras.CalculadoraDesempenho;
import com.albano.edumanager.regras.SituacaoDesempenho;
import com.albano.edumanager.regras.ValidacaoException;
import com.albano.edumanager.regras.ValidadorNota;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class NotaServicoTest {
    private NotaRepositorioMemoria nr;
    private NotaServico sv;
    private int idAluno;

    @BeforeEach
    void preparar() {
        AlunoRepositorioMemoria ar = new AlunoRepositorioMemoria();
        idAluno = ar.inserir(new Aluno(0, "Ana", "a@s.com", LocalDate.of(2008, 1, 1), LocalDate.of(2024, 1, 1), null,
                null, new Turma(1, "1A", 2025)));
        DisciplinaRepositorioMemoria dr = new DisciplinaRepositorioMemoria().com(new Disciplina(1, "Matemática", 80, null));
        nr = new NotaRepositorioMemoria();
        sv = new NotaServico(nr, ar, dr, new ValidadorNota(), new CalculadoraDesempenho());
    }

    @Test
    void lancaENotaEListaPorAluno() {
        int id = sv.lancar(idAluno, 1, 1, 8.5);
        assertEquals(1, sv.listarPorAluno(idAluno).size());
        assertEquals(8.5, sv.listarPorAluno(idAluno).get(0).getValor(), 0.0001);
        assertEquals(id, sv.listarPorAluno(idAluno).get(0).getId());
        assertEquals("Matemática", sv.listarPorAluno(idAluno).get(0).getDisciplina().getNome());
    }

    @Test
    void notaForaDaFaixaEhRecusada() {
        assertThrows(ValidacaoException.class, () -> sv.lancar(idAluno, 1, 1, 10.5));
        assertThrows(ValidacaoException.class, () -> sv.lancar(idAluno, 1, 5, 7.0));
    }

    @Test
    void notaDuplicadaNoMesmoBimestreEhRecusada() {
        sv.lancar(idAluno, 1, 1, 7.0);
        assertThrows(ValidacaoException.class, () -> sv.lancar(idAluno, 1, 1, 9.0));
        sv.lancar(idAluno, 1, 2, 9.0);
        assertEquals(2, sv.listarPorAluno(idAluno).size());
    }

    @Test
    void alunoOuDisciplinaInexistenteSaoRecusados() {
        assertThrows(ValidacaoException.class, () -> sv.lancar(99, 1, 1, 7.0));
        assertThrows(ValidacaoException.class, () -> sv.lancar(idAluno, 99, 1, 7.0));
    }

    @Test
    void mediaDoAlunoConsideraTodasAsNotas() {
        sv.lancar(idAluno, 1, 1, 6.0);
        sv.lancar(idAluno, 1, 2, 9.0);
        assertEquals(7.5, sv.mediaDoAluno(idAluno), 0.0001);
    }

    @Test
    void resumoTraNotasMediaESituacao() {
        sv.lancar(idAluno, 1, 1, 4.0);
        sv.lancar(idAluno, 1, 2, 6.0);
        ResumoNotas r = sv.resumo(idAluno);
        assertEquals(2, r.notas().size());
        assertEquals(5.0, r.media(), 0.0001);
        assertEquals(SituacaoDesempenho.RUIM, r.situacao());
    }

    @Test
    void exclusaoDeNotaInexistenteLancaExcecao() {
        assertThrows(ValidacaoException.class, () -> sv.excluir(123));
    }

    @Test
    void relatorioClassificaCadaAluno() {
        sv.lancar(idAluno, 1, 1, 9.0);
        sv.lancar(idAluno, 1, 2, 8.0);
        DesempenhoServico ds = new DesempenhoServico(nr, new CalculadoraDesempenho());
        assertEquals(SituacaoDesempenho.OTIMA, ds.relatorio().get(0).situacao());
        assertEquals(8.5, ds.relatorio().get(0).media(), 0.0001);
    }
}

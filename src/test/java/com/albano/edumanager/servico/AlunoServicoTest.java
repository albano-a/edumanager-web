package com.albano.edumanager.servico;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.albano.edumanager.fakes.AlunoRepositorioMemoria;
import com.albano.edumanager.fakes.TurmaRepositorioMemoria;
import com.albano.edumanager.modelo.Aluno;
import com.albano.edumanager.modelo.Turma;
import com.albano.edumanager.regras.GeradorEmail;
import com.albano.edumanager.regras.ValidacaoException;
import com.albano.edumanager.regras.ValidadorAluno;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AlunoServicoTest {
    private final Clock rl = Clock.fixed(Instant.parse("2025-06-01T12:00:00Z"), ZoneOffset.UTC);
    private AlunoRepositorioMemoria ar;
    private AlunoServico sv;

    @BeforeEach
    void preparar() {
        ar = new AlunoRepositorioMemoria();
        TurmaRepositorioMemoria tr = new TurmaRepositorioMemoria().com(new Turma(1, "1A", 2025));
        sv = new AlunoServico(ar, tr, new ValidadorAluno(rl), new GeradorEmail(), rl);
    }

    private Aluno novo(String nome, String cpf) {
        return new Aluno(0, nome, null, LocalDate.of(2008, 5, 10), null, cpf, null, new Turma(1, null, 0));
    }

    @Test
    void cadastroDefineMatriculaEmailETurmaCompleta() {
        int id = sv.cadastrar(novo("  Maria Souza ", "12345678901"));
        Aluno a = sv.buscar(id).orElseThrow();
        assertEquals(LocalDate.of(2025, 6, 1), a.getDataMatricula());
        assertEquals("maria.souza@student.com", a.getEmail());
        assertEquals("Maria Souza", a.getNome());
        assertEquals("1A", a.getTurma().getNome());
    }

    @Test
    void nomesIguaisGanhamEmailsDiferentes() {
        int a = sv.cadastrar(novo("Ana Lima", null));
        int b = sv.cadastrar(novo("Ana Lima", null));
        assertEquals("ana.lima@student.com", sv.buscar(a).orElseThrow().getEmail());
        assertEquals("ana.lima2@student.com", sv.buscar(b).orElseThrow().getEmail());
    }

    @Test
    void cpfDuplicadoEhRecusado() {
        sv.cadastrar(novo("Ana Lima", "12345678901"));
        assertThrows(ValidacaoException.class, () -> sv.cadastrar(novo("Beto Dias", "12345678901")));
        assertEquals(1, ar.contar());
    }

    @Test
    void turmaInexistenteEhRecusada() {
        Aluno a = novo("Ana Lima", null);
        a.setTurma(new Turma(99, null, 0));
        assertThrows(ValidacaoException.class, () -> sv.cadastrar(a));
    }

    @Test
    void dadosInvalidosNaoChegamAoRepositorio() {
        assertThrows(ValidacaoException.class, () -> sv.cadastrar(novo("", null)));
        assertEquals(0, ar.contar());
    }

    @Test
    void atualizacaoPreservaCpfETelefone() {
        Aluno a = novo("Ana Lima", "12345678901");
        a.setTelefone("11999998888");
        int id = sv.cadastrar(a);
        Aluno e = sv.buscar(id).orElseThrow();
        e.setNome("Ana Lima Souza");
        sv.atualizar(e);
        Aluno r = sv.buscar(id).orElseThrow();
        assertEquals("12345678901", r.getCpf());
        assertEquals("11999998888", r.getTelefone());
        assertEquals("ana.lima.souza@student.com", r.getEmail());
    }

    @Test
    void atualizarOuExcluirInexistenteLancaExcecao() {
        Aluno a = novo("Ana Lima", null);
        a.setId(77);
        assertThrows(ValidacaoException.class, () -> sv.atualizar(a));
        assertThrows(ValidacaoException.class, () -> sv.excluir(77));
    }

    @Test
    void exclusaoRemoveDaLista() {
        int id = sv.cadastrar(novo("Ana Lima", null));
        sv.excluir(id);
        assertTrue(sv.listar().isEmpty());
    }
}

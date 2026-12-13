package com.albano.edumanager.servico;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.albano.edumanager.fakes.DisciplinaRepositorioMemoria;
import com.albano.edumanager.fakes.ProfessorRepositorioMemoria;
import com.albano.edumanager.modelo.Disciplina;
import com.albano.edumanager.modelo.Professor;
import com.albano.edumanager.regras.GeradorEmail;
import com.albano.edumanager.regras.ValidacaoException;
import com.albano.edumanager.regras.ValidadorDisciplina;
import com.albano.edumanager.regras.ValidadorProfessor;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProfessorEDisciplinaServicoTest {
    private final Clock rl = Clock.fixed(Instant.parse("2025-06-01T12:00:00Z"), ZoneOffset.UTC);
    private ProfessorServico ps;
    private DisciplinaServico ds;

    @BeforeEach
    void preparar() {
        ProfessorRepositorioMemoria pr = new ProfessorRepositorioMemoria();
        ps = new ProfessorServico(pr, new ValidadorProfessor(rl), new GeradorEmail());
        ds = new DisciplinaServico(new DisciplinaRepositorioMemoria(), pr, new ValidadorDisciplina());
    }

    private Professor prof(String nome) {
        return new Professor(0, nome, "Matemática", null, null, null);
    }

    @Test
    void professorGanhaEmailInstitucional() {
        int id = ps.cadastrar(prof("João Silva"));
        assertEquals("joao.silva@edumanager.com", ps.buscar(id).orElseThrow().getEmail());
    }

    @Test
    void professoresHomonimosGanhamEmailsDiferentes() {
        int a = ps.cadastrar(prof("João Silva"));
        int b = ps.cadastrar(prof("João Silva"));
        assertEquals("joao.silva2@edumanager.com", ps.buscar(b).orElseThrow().getEmail());
        assertEquals("joao.silva@edumanager.com", ps.buscar(a).orElseThrow().getEmail());
    }

    @Test
    void professorSemEspecialidadeEhRecusado() {
        Professor p = prof("Ana");
        p.setEspecialidade("");
        assertThrows(ValidacaoException.class, () -> ps.cadastrar(p));
    }

    @Test
    void atualizacaoMantemTodosOsCampos() {
        Professor p = prof("Ana Lima");
        p.setTelefone("11988887777");
        int id = ps.cadastrar(p);
        Professor e = ps.buscar(id).orElseThrow();
        e.setEspecialidade("Física");
        ps.atualizar(e);
        Professor r = ps.buscar(id).orElseThrow();
        assertEquals("Física", r.getEspecialidade());
        assertEquals("11988887777", r.getTelefone());
    }

    @Test
    void disciplinaExigeProfessorExistente() {
        Disciplina d = new Disciplina(0, "Física I", 60, new Professor(42, null, null, null, null, null));
        assertThrows(ValidacaoException.class, () -> ds.cadastrar(d));
        int idp = ps.cadastrar(prof("Ana Lima"));
        d.setProfessor(new Professor(idp, null, null, null, null, null));
        int idd = ds.cadastrar(d);
        assertEquals("Ana Lima", ds.buscar(idd).orElseThrow().getProfessor().getNome());
    }

    @Test
    void atualizacaoDeDisciplinaPersisteCargaHoraria() {
        int idp = ps.cadastrar(prof("Ana Lima"));
        int idd = ds.cadastrar(new Disciplina(0, "Física I", 60, new Professor(idp, null, null, null, null, null)));
        Disciplina d = ds.buscar(idd).orElseThrow();
        d.setCargaHoraria(90);
        ds.atualizar(d);
        assertEquals(90, ds.buscar(idd).orElseThrow().getCargaHoraria());
    }

    @Test
    void excluirInexistenteLancaExcecao() {
        assertThrows(ValidacaoException.class, () -> ps.excluir(9));
        assertThrows(ValidacaoException.class, () -> ds.excluir(9));
    }
}

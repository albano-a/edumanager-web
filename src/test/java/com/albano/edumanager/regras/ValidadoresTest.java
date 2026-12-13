package com.albano.edumanager.regras;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.albano.edumanager.modelo.Aluno;
import com.albano.edumanager.modelo.Disciplina;
import com.albano.edumanager.modelo.Nota;
import com.albano.edumanager.modelo.Professor;
import com.albano.edumanager.modelo.Turma;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ValidadoresTest {
    private final Clock rl = Clock.fixed(Instant.parse("2025-06-01T12:00:00Z"), ZoneOffset.UTC);
    private final Disciplina disc = new Disciplina(1, "Matemática", 80, new Professor(1, "João", "Mat", null, null, null));

    private Aluno alunoOk() {
        return new Aluno(0, "Maria Souza", null, LocalDate.of(2008, 5, 10), null, "12345678901", "11999998888",
                new Turma(1, "1A", 2025));
    }

    @Test
    void alunoCompletoEhValido() {
        assertTrue(new ValidadorAluno(rl).validar(alunoOk()).isEmpty());
    }

    @Test
    void alunoSemNomeNemTurmaGeraDoisErros() {
        Aluno a = alunoOk();
        a.setNome(" ");
        a.setTurma(null);
        assertEquals(2, new ValidadorAluno(rl).validar(a).size());
    }

    @Test
    void nascimentoNoFuturoEhRecusado() {
        Aluno a = alunoOk();
        a.setDataNascimento(LocalDate.of(2025, 6, 2));
        assertEquals(1, new ValidadorAluno(rl).validar(a).size());
    }

    @Test
    void nascimentoHojeEhAceito() {
        Aluno a = alunoOk();
        a.setDataNascimento(LocalDate.of(2025, 6, 1));
        assertTrue(new ValidadorAluno(rl).validar(a).isEmpty());
    }

    @Test
    void cpfETelefoneSaoOpcionaisMasPrecisamTerFormato() {
        Aluno a = alunoOk();
        a.setCpf(null);
        a.setTelefone("");
        assertTrue(new ValidadorAluno(rl).validar(a).isEmpty());
        a.setCpf("123");
        a.setTelefone("12");
        assertEquals(2, new ValidadorAluno(rl).validar(a).size());
    }

    @Test
    void exigirLancaComAsMensagens() {
        Aluno a = alunoOk();
        a.setNome("");
        ValidacaoException ex = assertThrows(ValidacaoException.class, () -> new ValidadorAluno(rl).exigir(a));
        assertEquals(1, ex.getErros().size());
        assertTrue(ex.getMessage().contains("Nome"));
    }

    @ParameterizedTest
    @CsvSource({"0.0,1,0", "10.0,4,0", "10.01,1,1", "-0.1,1,1", "7.0,0,1", "7.0,5,1", "11.0,5,2"})
    void validaFaixasDeNotaEBimestre(double valor, int bim, int erros) {
        assertEquals(erros, new ValidadorNota().validar(new Nota(0, 1, disc, bim, valor)).size());
    }

    @Test
    void notaExigeAlunoEDisciplina() {
        assertEquals(2, new ValidadorNota().validar(new Nota(0, 0, null, 1, 5.0)).size());
    }

    @Test
    void notaNaoNumericaEhRecusada() {
        assertEquals(1, new ValidadorNota().validar(new Nota(0, 1, disc, 1, Double.NaN)).size());
    }

    @Test
    void professorExigeNomeEEspecialidade() {
        Professor p = new Professor(0, "", "", null, null, null);
        assertEquals(2, new ValidadorProfessor(rl).validar(p).size());
        p.setNome("Ana");
        p.setEspecialidade("Física");
        assertTrue(new ValidadorProfessor(rl).validar(p).isEmpty());
    }

    @Test
    void disciplinaExigeCargaPositivaEProfessor() {
        Disciplina d = new Disciplina(0, "Física", 0, null);
        assertEquals(2, new ValidadorDisciplina().validar(d).size());
        d.setCargaHoraria(60);
        d.setProfessor(new Professor(3, "Ana", "Física", null, null, null));
        assertTrue(new ValidadorDisciplina().validar(d).isEmpty());
    }
}

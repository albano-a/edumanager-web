package com.albano.edumanager;

import com.albano.edumanager.regras.CalculadoraDesempenho;
import com.albano.edumanager.regras.GeradorEmail;
import com.albano.edumanager.regras.ValidadorAluno;
import com.albano.edumanager.regras.ValidadorDisciplina;
import com.albano.edumanager.regras.ValidadorNota;
import com.albano.edumanager.regras.ValidadorProfessor;
import com.albano.edumanager.repositorio.AlunoRepositorio;
import com.albano.edumanager.repositorio.DisciplinaRepositorio;
import com.albano.edumanager.repositorio.NotaRepositorio;
import com.albano.edumanager.repositorio.ProfessorRepositorio;
import com.albano.edumanager.repositorio.TurmaRepositorio;
import com.albano.edumanager.repositorio.jdbc.ConexaoProvider;
import com.albano.edumanager.repositorio.jdbc.JdbcAlunoRepositorio;
import com.albano.edumanager.repositorio.jdbc.JdbcDisciplinaRepositorio;
import com.albano.edumanager.repositorio.jdbc.JdbcNotaRepositorio;
import com.albano.edumanager.repositorio.jdbc.JdbcProfessorRepositorio;
import com.albano.edumanager.repositorio.jdbc.JdbcTurmaRepositorio;
import com.albano.edumanager.servico.AlunoServico;
import com.albano.edumanager.servico.DesempenhoServico;
import com.albano.edumanager.servico.DisciplinaServico;
import com.albano.edumanager.servico.NotaServico;
import com.albano.edumanager.servico.PainelServico;
import com.albano.edumanager.servico.ProfessorServico;
import com.albano.edumanager.servico.TurmaServico;
import java.time.Clock;

public class FabricaServicos {
    private final AlunoServico alunos;
    private final ProfessorServico professores;
    private final DisciplinaServico disciplinas;
    private final TurmaServico turmas;
    private final NotaServico notas;
    private final DesempenhoServico desempenho;
    private final PainelServico painel;

    public static FabricaServicos jdbc(ConexaoProvider cp, Clock rl) {
        return new FabricaServicos(new JdbcAlunoRepositorio(cp), new JdbcProfessorRepositorio(cp),
                new JdbcDisciplinaRepositorio(cp), new JdbcTurmaRepositorio(cp), new JdbcNotaRepositorio(cp), rl);
    }

    public FabricaServicos(AlunoRepositorio ar, ProfessorRepositorio pr, DisciplinaRepositorio dr,
            TurmaRepositorio tr, NotaRepositorio nr, Clock rl) {
        GeradorEmail ge = new GeradorEmail();
        CalculadoraDesempenho cd = new CalculadoraDesempenho();
        alunos = new AlunoServico(ar, tr, new ValidadorAluno(rl), ge, rl);
        professores = new ProfessorServico(pr, new ValidadorProfessor(rl), ge);
        disciplinas = new DisciplinaServico(dr, pr, new ValidadorDisciplina());
        turmas = new TurmaServico(tr);
        notas = new NotaServico(nr, ar, dr, new ValidadorNota(), cd);
        desempenho = new DesempenhoServico(nr, cd);
        painel = new PainelServico(ar, pr, dr, tr);
    }

    public AlunoServico alunos() { return alunos; }
    public ProfessorServico professores() { return professores; }
    public DisciplinaServico disciplinas() { return disciplinas; }
    public TurmaServico turmas() { return turmas; }
    public NotaServico notas() { return notas; }
    public DesempenhoServico desempenho() { return desempenho; }
    public PainelServico painel() { return painel; }
}

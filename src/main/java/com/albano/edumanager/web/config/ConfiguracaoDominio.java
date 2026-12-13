package com.albano.edumanager.web.config;

import com.albano.edumanager.FabricaServicos;
import com.albano.edumanager.repositorio.AlunoRepositorio;
import com.albano.edumanager.repositorio.DisciplinaRepositorio;
import com.albano.edumanager.repositorio.NotaRepositorio;
import com.albano.edumanager.repositorio.ProfessorRepositorio;
import com.albano.edumanager.repositorio.TurmaRepositorio;
import com.albano.edumanager.servico.AlunoServico;
import com.albano.edumanager.servico.DesempenhoServico;
import com.albano.edumanager.servico.DisciplinaServico;
import com.albano.edumanager.servico.NotaServico;
import com.albano.edumanager.servico.PainelServico;
import com.albano.edumanager.servico.ProfessorServico;
import com.albano.edumanager.servico.TurmaServico;
import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfiguracaoDominio {

    @Bean
    Clock relogio() {
        return Clock.systemDefaultZone();
    }

    @Bean
    FabricaServicos fabricaServicos(AlunoRepositorio ar, ProfessorRepositorio pr, DisciplinaRepositorio dr,
            TurmaRepositorio tr, NotaRepositorio nr, Clock rl) {
        return new FabricaServicos(ar, pr, dr, tr, nr, rl);
    }

    @Bean
    AlunoServico alunoServico(FabricaServicos f) {
        return f.alunos();
    }

    @Bean
    ProfessorServico professorServico(FabricaServicos f) {
        return f.professores();
    }

    @Bean
    DisciplinaServico disciplinaServico(FabricaServicos f) {
        return f.disciplinas();
    }

    @Bean
    TurmaServico turmaServico(FabricaServicos f) {
        return f.turmas();
    }

    @Bean
    NotaServico notaServico(FabricaServicos f) {
        return f.notas();
    }

    @Bean
    DesempenhoServico desempenhoServico(FabricaServicos f) {
        return f.desempenho();
    }

    @Bean
    PainelServico painelServico(FabricaServicos f) {
        return f.painel();
    }
}

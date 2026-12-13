package com.albano.edumanager.web;

import com.albano.edumanager.fakes.AlunoRepositorioMemoria;
import com.albano.edumanager.fakes.DisciplinaRepositorioMemoria;
import com.albano.edumanager.fakes.NotaRepositorioMemoria;
import com.albano.edumanager.fakes.ProfessorRepositorioMemoria;
import com.albano.edumanager.fakes.TurmaRepositorioMemoria;
import com.albano.edumanager.modelo.Disciplina;
import com.albano.edumanager.modelo.Professor;
import com.albano.edumanager.modelo.Turma;
import com.albano.edumanager.repositorio.AlunoRepositorio;
import com.albano.edumanager.repositorio.DisciplinaRepositorio;
import com.albano.edumanager.repositorio.NotaRepositorio;
import com.albano.edumanager.repositorio.ProfessorRepositorio;
import com.albano.edumanager.repositorio.TurmaRepositorio;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

@TestConfiguration
@Profile("teste")
public class ConfiguracaoTeste {

    @Bean
    AlunoRepositorio alunoRepositorio() {
        return new AlunoRepositorioMemoria();
    }

    @Bean
    ProfessorRepositorio professorRepositorio() {
        ProfessorRepositorioMemoria r = new ProfessorRepositorioMemoria();
        r.inserir(new Professor(0, "Marcos Pereira", "Matemática", "marcos.pereira@edumanager.com", null, null));
        return r;
    }

    @Bean
    DisciplinaRepositorio disciplinaRepositorio(ProfessorRepositorio pr) {
        DisciplinaRepositorioMemoria r = new DisciplinaRepositorioMemoria();
        r.inserir(new Disciplina(0, "Matemática I", 80, pr.buscarPorId(1).orElseThrow()));
        return r;
    }

    @Bean
    TurmaRepositorio turmaRepositorio() {
        return new TurmaRepositorioMemoria().com(new Turma(1, "1A", 2025)).com(new Turma(2, "1B", 2025));
    }

    @Bean
    NotaRepositorio notaRepositorio() {
        return new NotaRepositorioMemoria();
    }
}

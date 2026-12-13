package com.albano.edumanager.web.config;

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
import javax.sql.DataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("!teste")
public class ConfiguracaoJdbc {

    @Bean
    ConexaoProvider conexaoProvider(DataSource ds) {
        return ds::getConnection;
    }

    @Bean
    AlunoRepositorio alunoRepositorio(ConexaoProvider cp) {
        return new JdbcAlunoRepositorio(cp);
    }

    @Bean
    ProfessorRepositorio professorRepositorio(ConexaoProvider cp) {
        return new JdbcProfessorRepositorio(cp);
    }

    @Bean
    DisciplinaRepositorio disciplinaRepositorio(ConexaoProvider cp) {
        return new JdbcDisciplinaRepositorio(cp);
    }

    @Bean
    TurmaRepositorio turmaRepositorio(ConexaoProvider cp) {
        return new JdbcTurmaRepositorio(cp);
    }

    @Bean
    NotaRepositorio notaRepositorio(ConexaoProvider cp) {
        return new JdbcNotaRepositorio(cp);
    }
}

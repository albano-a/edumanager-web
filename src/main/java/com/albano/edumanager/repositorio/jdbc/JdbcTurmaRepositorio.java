package com.albano.edumanager.repositorio.jdbc;

import com.albano.edumanager.modelo.Turma;
import com.albano.edumanager.repositorio.TurmaRepositorio;
import java.util.List;
import java.util.Optional;

public class JdbcTurmaRepositorio implements TurmaRepositorio {
    private static final String BASE = "SELECT id_turma, nome, ano_letivo FROM turmas";
    private final ExecutorSql ex;

    public JdbcTurmaRepositorio(ConexaoProvider cp) {
        this.ex = new ExecutorSql(cp);
    }

    static Turma mapear(java.sql.ResultSet rs) throws java.sql.SQLException {
        return new Turma(rs.getInt("id_turma"), rs.getString("nome"), rs.getInt("ano_letivo"));
    }

    @Override
    public Optional<Turma> buscarPorId(int id) {
        return ex.primeiro(BASE + " WHERE id_turma = ?", ps -> ps.setInt(1, id), JdbcTurmaRepositorio::mapear);
    }

    @Override
    public List<Turma> listarTodas() {
        return ex.listar(BASE + " ORDER BY ano_letivo, nome", Binder.NENHUM, JdbcTurmaRepositorio::mapear);
    }

    @Override
    public int contar() {
        return ex.contar("SELECT COUNT(*) FROM turmas", Binder.NENHUM);
    }
}

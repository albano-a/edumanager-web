package com.albano.edumanager.repositorio.jdbc;

import com.albano.edumanager.modelo.Disciplina;
import com.albano.edumanager.modelo.Professor;
import com.albano.edumanager.repositorio.DisciplinaRepositorio;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class JdbcDisciplinaRepositorio implements DisciplinaRepositorio {
    private static final String BASE = "SELECT d.id_disciplina, d.nome, d.carga_horaria, "
            + "p.id_professor, p.nome AS prof_nome, p.especialidade, p.email AS prof_email, "
            + "p.telefone AS prof_tel, p.data_admissao "
            + "FROM disciplinas d LEFT JOIN professors p ON p.id_professor = d.id_professor";
    private final ExecutorSql ex;

    public JdbcDisciplinaRepositorio(ConexaoProvider cp) {
        this.ex = new ExecutorSql(cp);
    }

    static Disciplina mapear(ResultSet rs) throws SQLException {
        Professor p = new Professor(rs.getInt("id_professor"), rs.getString("prof_nome"),
                rs.getString("especialidade"), rs.getString("prof_email"), rs.getString("prof_tel"),
                Datas.ler(rs, "data_admissao"));
        return new Disciplina(rs.getInt("id_disciplina"), rs.getString("nome"), rs.getInt("carga_horaria"), p);
    }

    @Override
    public int inserir(Disciplina d) {
        return ex.inserir("INSERT INTO disciplinas (nome, id_professor, carga_horaria) VALUES (?, ?, ?)", ps -> {
            ps.setString(1, d.getNome());
            ps.setInt(2, d.getProfessor().getId());
            ps.setInt(3, d.getCargaHoraria());
        });
    }

    @Override
    public Optional<Disciplina> buscarPorId(int id) {
        return ex.primeiro(BASE + " WHERE d.id_disciplina = ?", ps -> ps.setInt(1, id),
                JdbcDisciplinaRepositorio::mapear);
    }

    @Override
    public List<Disciplina> listarTodas() {
        return ex.listar(BASE + " ORDER BY d.nome", Binder.NENHUM, JdbcDisciplinaRepositorio::mapear);
    }

    @Override
    public boolean atualizar(Disciplina d) {
        return ex.executar(
                "UPDATE disciplinas SET nome = ?, id_professor = ?, carga_horaria = ? WHERE id_disciplina = ?", ps -> {
                    ps.setString(1, d.getNome());
                    ps.setInt(2, d.getProfessor().getId());
                    ps.setInt(3, d.getCargaHoraria());
                    ps.setInt(4, d.getId());
                }) > 0;
    }

    @Override
    public boolean excluir(int id) {
        return ex.executar("DELETE FROM disciplinas WHERE id_disciplina = ?", ps -> ps.setInt(1, id)) > 0;
    }

    @Override
    public int contar() {
        return ex.contar("SELECT COUNT(*) FROM disciplinas", Binder.NENHUM);
    }
}

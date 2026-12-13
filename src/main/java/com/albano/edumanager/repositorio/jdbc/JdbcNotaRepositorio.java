package com.albano.edumanager.repositorio.jdbc;

import com.albano.edumanager.modelo.Disciplina;
import com.albano.edumanager.modelo.Nota;
import com.albano.edumanager.repositorio.MediaAluno;
import com.albano.edumanager.repositorio.NotaRepositorio;
import java.util.List;

public class JdbcNotaRepositorio implements NotaRepositorio {
    private final ExecutorSql ex;

    public JdbcNotaRepositorio(ConexaoProvider cp) {
        this.ex = new ExecutorSql(cp);
    }

    @Override
    public int inserir(Nota n) {
        return ex.inserir("INSERT INTO notas (id_aluno, id_disciplina, bimestre, valor_nota, data_registro) "
                + "VALUES (?, ?, ?, ?, CURDATE())", ps -> {
                    ps.setInt(1, n.getIdAluno());
                    ps.setInt(2, n.getDisciplina().getId());
                    ps.setInt(3, n.getBimestre());
                    ps.setDouble(4, n.getValor());
                });
    }

    @Override
    public List<Nota> listarPorAluno(int idAluno) {
        return ex.listar("SELECT n.id_nota, n.id_aluno, n.bimestre, n.valor_nota, d.id_disciplina, d.nome, "
                + "d.carga_horaria FROM notas n JOIN disciplinas d ON d.id_disciplina = n.id_disciplina "
                + "WHERE n.id_aluno = ? ORDER BY d.nome, n.bimestre", ps -> ps.setInt(1, idAluno), rs -> {
                    Disciplina d = new Disciplina(rs.getInt("id_disciplina"), rs.getString("nome"),
                            rs.getInt("carga_horaria"), null);
                    return new Nota(rs.getInt("id_nota"), rs.getInt("id_aluno"), d, rs.getInt("bimestre"),
                            rs.getDouble("valor_nota"));
                });
    }

    @Override
    public boolean excluir(int id) {
        return ex.executar("DELETE FROM notas WHERE id_nota = ?", ps -> ps.setInt(1, id)) > 0;
    }

    @Override
    public boolean existe(int idAluno, int idDisciplina, int bimestre) {
        return ex.contar("SELECT COUNT(*) FROM notas WHERE id_aluno = ? AND id_disciplina = ? AND bimestre = ?",
                ps -> {
                    ps.setInt(1, idAluno);
                    ps.setInt(2, idDisciplina);
                    ps.setInt(3, bimestre);
                }) > 0;
    }

    @Override
    public List<MediaAluno> mediasPorAluno() {
        return ex.listar("SELECT a.id_aluno, a.nome, COALESCE(AVG(n.valor_nota), 0) AS media "
                + "FROM alunos a LEFT JOIN notas n ON n.id_aluno = a.id_aluno "
                + "GROUP BY a.id_aluno, a.nome ORDER BY a.nome", Binder.NENHUM,
                rs -> new MediaAluno(rs.getInt("id_aluno"), rs.getString("nome"), rs.getDouble("media")));
    }
}

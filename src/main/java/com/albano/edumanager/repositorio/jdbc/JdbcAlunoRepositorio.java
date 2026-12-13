package com.albano.edumanager.repositorio.jdbc;

import com.albano.edumanager.modelo.Aluno;
import com.albano.edumanager.modelo.Turma;
import com.albano.edumanager.repositorio.AlunoRepositorio;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class JdbcAlunoRepositorio implements AlunoRepositorio {
    private static final String BASE = "SELECT a.id_aluno, a.nome, a.email, a.data_nascimento, a.data_matricula, "
            + "a.cpf, a.telefone, t.id_turma, t.nome AS turma_nome, t.ano_letivo "
            + "FROM alunos a JOIN turmas t ON t.id_turma = a.id_turma";
    private final ExecutorSql ex;

    public JdbcAlunoRepositorio(ConexaoProvider cp) {
        this.ex = new ExecutorSql(cp);
    }

    static Aluno mapear(ResultSet rs) throws SQLException {
        Turma t = new Turma(rs.getInt("id_turma"), rs.getString("turma_nome"), rs.getInt("ano_letivo"));
        return new Aluno(rs.getInt("id_aluno"), rs.getString("nome"), rs.getString("email"),
                Datas.ler(rs, "data_nascimento"), Datas.ler(rs, "data_matricula"), rs.getString("cpf"),
                rs.getString("telefone"), t);
    }

    @Override
    public int inserir(Aluno a) {
        return ex.inserir("INSERT INTO alunos (nome, email, data_nascimento, id_turma, data_matricula, cpf, telefone) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)", ps -> {
                    ps.setString(1, a.getNome());
                    Datas.texto(ps, 2, a.getEmail());
                    Datas.gravar(ps, 3, a.getDataNascimento());
                    ps.setInt(4, a.getTurma().getId());
                    Datas.gravar(ps, 5, a.getDataMatricula());
                    Datas.texto(ps, 6, a.getCpf());
                    Datas.texto(ps, 7, a.getTelefone());
                });
    }

    @Override
    public Optional<Aluno> buscarPorId(int id) {
        return ex.primeiro(BASE + " WHERE a.id_aluno = ?", ps -> ps.setInt(1, id), JdbcAlunoRepositorio::mapear);
    }

    @Override
    public List<Aluno> listarTodos() {
        return ex.listar(BASE + " ORDER BY a.nome", Binder.NENHUM, JdbcAlunoRepositorio::mapear);
    }

    @Override
    public List<Aluno> listarPorTurma(int idTurma) {
        return ex.listar(BASE + " WHERE a.id_turma = ? ORDER BY a.nome", ps -> ps.setInt(1, idTurma),
                JdbcAlunoRepositorio::mapear);
    }

    @Override
    public List<Aluno> ultimosMatriculados(int limite) {
        return ex.listar(BASE + " ORDER BY a.data_matricula DESC, a.id_aluno DESC LIMIT ?", ps -> ps.setInt(1, limite),
                JdbcAlunoRepositorio::mapear);
    }

    @Override
    public boolean atualizar(Aluno a) {
        return ex.executar("UPDATE alunos SET nome = ?, email = ?, data_nascimento = ?, id_turma = ?, "
                + "cpf = ?, telefone = ? WHERE id_aluno = ?", ps -> {
                    ps.setString(1, a.getNome());
                    Datas.texto(ps, 2, a.getEmail());
                    Datas.gravar(ps, 3, a.getDataNascimento());
                    ps.setInt(4, a.getTurma().getId());
                    Datas.texto(ps, 5, a.getCpf());
                    Datas.texto(ps, 6, a.getTelefone());
                    ps.setInt(7, a.getId());
                }) > 0;
    }

    @Override
    public boolean excluir(int id) {
        return ex.executar("DELETE FROM alunos WHERE id_aluno = ?", ps -> ps.setInt(1, id)) > 0;
    }

    @Override
    public int contar() {
        return ex.contar("SELECT COUNT(*) FROM alunos", Binder.NENHUM);
    }

    @Override
    public boolean existeCpf(String cpf, int ignorarId) {
        return ex.contar("SELECT COUNT(*) FROM alunos WHERE cpf = ? AND id_aluno <> ?", ps -> {
            ps.setString(1, cpf);
            ps.setInt(2, ignorarId);
        }) > 0;
    }

    @Override
    public boolean existeEmail(String email, int ignorarId) {
        return ex.contar("SELECT COUNT(*) FROM alunos WHERE email = ? AND id_aluno <> ?", ps -> {
            ps.setString(1, email);
            ps.setInt(2, ignorarId);
        }) > 0;
    }
}

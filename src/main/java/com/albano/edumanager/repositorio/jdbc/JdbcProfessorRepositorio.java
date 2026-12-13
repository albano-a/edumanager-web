package com.albano.edumanager.repositorio.jdbc;

import com.albano.edumanager.modelo.Professor;
import com.albano.edumanager.repositorio.ProfessorRepositorio;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class JdbcProfessorRepositorio implements ProfessorRepositorio {
    private static final String BASE =
            "SELECT id_professor, nome, especialidade, email, telefone, data_admissao FROM professors";
    private final ExecutorSql ex;

    public JdbcProfessorRepositorio(ConexaoProvider cp) {
        this.ex = new ExecutorSql(cp);
    }

    static Professor mapear(ResultSet rs) throws SQLException {
        return new Professor(rs.getInt("id_professor"), rs.getString("nome"), rs.getString("especialidade"),
                rs.getString("email"), rs.getString("telefone"), Datas.ler(rs, "data_admissao"));
    }

    @Override
    public int inserir(Professor p) {
        return ex.inserir(
                "INSERT INTO professors (nome, especialidade, email, telefone, data_admissao) VALUES (?, ?, ?, ?, ?)",
                ps -> {
                    ps.setString(1, p.getNome());
                    ps.setString(2, p.getEspecialidade());
                    Datas.texto(ps, 3, p.getEmail());
                    Datas.texto(ps, 4, p.getTelefone());
                    Datas.gravar(ps, 5, p.getDataAdmissao());
                });
    }

    @Override
    public Optional<Professor> buscarPorId(int id) {
        return ex.primeiro(BASE + " WHERE id_professor = ?", ps -> ps.setInt(1, id), JdbcProfessorRepositorio::mapear);
    }

    @Override
    public List<Professor> listarTodos() {
        return ex.listar(BASE + " ORDER BY nome", Binder.NENHUM, JdbcProfessorRepositorio::mapear);
    }

    @Override
    public boolean atualizar(Professor p) {
        return ex.executar(
                "UPDATE professors SET nome = ?, especialidade = ?, email = ?, telefone = ?, data_admissao = ? WHERE id_professor = ?",
                ps -> {
                    ps.setString(1, p.getNome());
                    ps.setString(2, p.getEspecialidade());
                    Datas.texto(ps, 3, p.getEmail());
                    Datas.texto(ps, 4, p.getTelefone());
                    Datas.gravar(ps, 5, p.getDataAdmissao());
                    ps.setInt(6, p.getId());
                }) > 0;
    }

    @Override
    public boolean excluir(int id) {
        return ex.executar("DELETE FROM professors WHERE id_professor = ?", ps -> ps.setInt(1, id)) > 0;
    }

    @Override
    public int contar() {
        return ex.contar("SELECT COUNT(*) FROM professors", Binder.NENHUM);
    }

    @Override
    public boolean existeEmail(String email, int ignorarId) {
        return ex.contar("SELECT COUNT(*) FROM professors WHERE email = ? AND id_professor <> ?", ps -> {
            ps.setString(1, email);
            ps.setInt(2, ignorarId);
        }) > 0;
    }
}

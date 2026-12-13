package com.albano.edumanager.repositorio.jdbc;

import com.albano.edumanager.repositorio.RepositorioException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExecutorSql {
    private final ConexaoProvider cp;

    public ExecutorSql(ConexaoProvider cp) {
        this.cp = cp;
    }

    public <T> List<T> listar(String sql, Binder b, Mapeador<T> m) {
        try (Connection cn = cp.abrir(); PreparedStatement ps = cn.prepareStatement(sql)) {
            b.aplicar(ps);
            try (ResultSet rs = ps.executeQuery()) {
                List<T> l = new ArrayList<>();
                while (rs.next()) {
                    l.add(m.mapear(rs));
                }
                return l;
            }
        } catch (SQLException e) {
            throw new RepositorioException("Falha na consulta: " + e.getMessage(), e);
        }
    }

    public <T> Optional<T> primeiro(String sql, Binder b, Mapeador<T> m) {
        return listar(sql, b, m).stream().findFirst();
    }

    public int contar(String sql, Binder b) {
        return primeiro(sql, b, rs -> rs.getInt(1)).orElse(0);
    }

    public int executar(String sql, Binder b) {
        try (Connection cn = cp.abrir(); PreparedStatement ps = cn.prepareStatement(sql)) {
            b.aplicar(ps);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RepositorioException("Falha na atualização: " + e.getMessage(), e);
        }
    }

    public int inserir(String sql, Binder b) {
        try (Connection cn = cp.abrir(); PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            b.aplicar(ps);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : -1;
            }
        } catch (SQLException e) {
            throw new RepositorioException("Falha na inserção: " + e.getMessage(), e);
        }
    }
}

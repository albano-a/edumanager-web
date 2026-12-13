package com.albano.edumanager.repositorio.jdbc;

import java.sql.PreparedStatement;
import java.sql.SQLException;

@FunctionalInterface
public interface Binder {
    Binder NENHUM = ps -> {
    };

    void aplicar(PreparedStatement ps) throws SQLException;
}

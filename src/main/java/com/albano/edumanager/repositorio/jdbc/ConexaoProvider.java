package com.albano.edumanager.repositorio.jdbc;

import java.sql.Connection;
import java.sql.SQLException;

@FunctionalInterface
public interface ConexaoProvider {
    Connection abrir() throws SQLException;
}

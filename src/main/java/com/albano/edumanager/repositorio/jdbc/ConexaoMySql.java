package com.albano.edumanager.repositorio.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoMySql implements ConexaoProvider {
    private final ConfiguracaoBanco cf;

    public ConexaoMySql(ConfiguracaoBanco cf) {
        this.cf = cf;
    }

    @Override
    public Connection abrir() throws SQLException {
        return DriverManager.getConnection(cf.url(), cf.usuario(), cf.senha());
    }
}

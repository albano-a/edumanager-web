package com.albano.edumanager.repositorio.jdbc;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public record ConfiguracaoBanco(String url, String usuario, String senha) {

    public static ConfiguracaoBanco carregar() {
        Properties p = new Properties();
        try (InputStream in = ConfiguracaoBanco.class.getResourceAsStream("/database.properties")) {
            if (in != null) {
                p.load(new java.io.InputStreamReader(in, StandardCharsets.UTF_8));
            }
        } catch (IOException e) {
            throw new IllegalStateException("Falha ao ler database.properties", e);
        }
        Path ext = Path.of("database.properties");
        if (Files.exists(ext)) {
            try (Reader r = Files.newBufferedReader(ext, StandardCharsets.UTF_8)) {
                p.load(r);
            } catch (IOException e) {
                throw new IllegalStateException("Falha ao ler " + ext.toAbsolutePath(), e);
            }
        }
        return new ConfiguracaoBanco(
                valor("DB_URL", p.getProperty("db.url")),
                valor("DB_USER", p.getProperty("db.user", "root")),
                valor("DB_PASS", p.getProperty("db.password", "")));
    }

    private static String valor(String env, String padrao) {
        String v = System.getenv(env);
        return v != null ? v : padrao;
    }
}

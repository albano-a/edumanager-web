package com.albano.edumanager.regras;

import java.text.Normalizer;

public class GeradorEmail {
    public static final String DOMINIO_ALUNO = "student.com";
    public static final String DOMINIO_PROFESSOR = "edumanager.com";

    public String paraAluno(String nome) {
        return base(nome) + "@" + DOMINIO_ALUNO;
    }

    public String paraProfessor(String nome) {
        return base(nome) + "@" + DOMINIO_PROFESSOR;
    }

    public String comSufixo(String email, int n) {
        int i = email.indexOf('@');
        return email.substring(0, i) + n + email.substring(i);
    }

    private String base(String nome) {
        String s = Normalizer.normalize(nome == null ? "" : nome.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase()
                .replaceAll("[^a-z0-9 ]", "")
                .trim()
                .replaceAll("\\s+", ".");
        return s.isEmpty() ? "usuario" : s;
    }
}

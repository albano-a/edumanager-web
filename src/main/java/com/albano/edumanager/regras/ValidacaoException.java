package com.albano.edumanager.regras;

import java.util.List;

public class ValidacaoException extends RuntimeException {
    private final List<String> erros;

    public ValidacaoException(List<String> erros) {
        super(String.join("; ", erros));
        this.erros = List.copyOf(erros);
    }

    public ValidacaoException(String erro) {
        this(List.of(erro));
    }

    public List<String> getErros() {
        return erros;
    }
}

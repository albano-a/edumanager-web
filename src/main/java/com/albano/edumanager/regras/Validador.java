package com.albano.edumanager.regras;

import java.util.List;

public interface Validador<T> {
    List<String> validar(T t);

    default void exigir(T t) {
        List<String> e = validar(t);
        if (!e.isEmpty()) {
            throw new ValidacaoException(e);
        }
    }
}

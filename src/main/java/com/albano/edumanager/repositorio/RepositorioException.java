package com.albano.edumanager.repositorio;

public class RepositorioException extends RuntimeException {

    public RepositorioException(String msg, Throwable causa) {
        super(msg, causa);
    }
}

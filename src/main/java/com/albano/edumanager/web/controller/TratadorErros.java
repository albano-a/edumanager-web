package com.albano.edumanager.web.controller;

import com.albano.edumanager.repositorio.RepositorioException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class TratadorErros {
    private static final Logger LOG = LoggerFactory.getLogger(TratadorErros.class);

    @ExceptionHandler(RepositorioException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String banco(RepositorioException e, Model m) {
        LOG.error("Falha de acesso a dados", e);
        m.addAttribute("mensagem", "Não foi possível acessar o banco de dados. Verifique se o MySQL está em execução.");
        return "erro";
    }
}

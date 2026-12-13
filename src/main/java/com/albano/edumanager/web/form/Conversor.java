package com.albano.edumanager.web.form;

import com.albano.edumanager.regras.ValidacaoException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

final class Conversor {

    private Conversor() {
    }

    static LocalDate data(String s, String campo) {
        if (s == null || s.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(s.trim());
        } catch (DateTimeParseException e) {
            throw new ValidacaoException(campo + " inválida.");
        }
    }

    static int inteiro(String s, String campo) {
        if (s == null || s.isBlank()) {
            return 0;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            throw new ValidacaoException(campo + " inválido.");
        }
    }

    static double decimal(String s, String campo) {
        if (s == null || s.isBlank()) {
            return Double.NaN;
        }
        try {
            return Double.parseDouble(s.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new ValidacaoException(campo + " inválida.");
        }
    }

    static String texto(LocalDate d) {
        return d == null ? "" : d.toString();
    }
}

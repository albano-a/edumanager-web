package com.albano.edumanager.regras;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class FormatosBrTest {

    @Test
    void cpfExigeOnzeDigitos() {
        assertTrue(FormatosBr.cpfValido("12345678901"));
        assertFalse(FormatosBr.cpfValido("1234567890"));
        assertFalse(FormatosBr.cpfValido("123.456.789-01"));
        assertFalse(FormatosBr.cpfValido(null));
    }

    @Test
    void digitosVerificadoresDeCpfReal() {
        assertTrue(FormatosBr.cpfComDigitosVerificadores("52998224725"));
        assertFalse(FormatosBr.cpfComDigitosVerificadores("52998224726"));
        assertFalse(FormatosBr.cpfComDigitosVerificadores("11111111111"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"1199998888", "11999998888"})
    void telefonesValidos(String t) {
        assertTrue(FormatosBr.telefoneValido(t));
    }

    @ParameterizedTest
    @ValueSource(strings = {"999998888", "119999988889", "(11)99999-8888", ""})
    void telefonesInvalidos(String t) {
        assertFalse(FormatosBr.telefoneValido(t));
    }

    @Test
    void somenteDigitosRemoveMascara() {
        assertEquals("11999998888", FormatosBr.somenteDigitos("(11) 99999-8888"));
        assertEquals("", FormatosBr.somenteDigitos(null));
    }
}

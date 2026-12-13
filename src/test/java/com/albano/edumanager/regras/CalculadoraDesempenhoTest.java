package com.albano.edumanager.regras;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.albano.edumanager.modelo.Disciplina;
import com.albano.edumanager.modelo.Nota;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CalculadoraDesempenhoTest {
    private final CalculadoraDesempenho cd = new CalculadoraDesempenho();

    @Test
    void mediaDeValoresSimples() {
        assertEquals(6.0, cd.media(List.of(8.0, 6.0, 4.0, 6.0)), 0.0001);
    }

    @Test
    void mediaDeListaVaziaOuNulaEZero() {
        assertEquals(0.0, cd.media(List.of()), 0.0001);
        assertEquals(0.0, cd.media(null), 0.0001);
        assertEquals(0.0, cd.mediaNotas(List.of()), 0.0001);
    }

    @Test
    void mediaDasNotasUsaOValorDeCadaNota() {
        Disciplina d = new Disciplina(1, "Matemática", 80, null);
        List<Nota> ns = List.of(new Nota(1, 1, d, 1, 7.0), new Nota(2, 1, d, 2, 8.0), new Nota(3, 1, d, 3, 9.0));
        assertEquals(8.0, cd.mediaNotas(ns), 0.0001);
    }

    @Test
    void aprovacaoNoLimiteDeSeis() {
        assertTrue(cd.aprovado(6.0));
        assertTrue(cd.aprovado(10.0));
        assertFalse(cd.aprovado(5.99));
    }

    @ParameterizedTest
    @CsvSource({"10.0,OTIMA", "8.0,OTIMA", "7.99,RAZOAVEL", "6.0,RAZOAVEL", "5.99,RUIM", "0.0,RUIM"})
    void classificaPorFaixaDeMedia(double media, SituacaoDesempenho esperada) {
        assertEquals(esperada, cd.classificar(media));
    }

    @Test
    void rotulosSaoLegiveis() {
        assertEquals("Ótima", SituacaoDesempenho.OTIMA.rotulo());
        assertEquals("Razoável", SituacaoDesempenho.RAZOAVEL.rotulo());
        assertEquals("Ruim", SituacaoDesempenho.RUIM.rotulo());
    }
}

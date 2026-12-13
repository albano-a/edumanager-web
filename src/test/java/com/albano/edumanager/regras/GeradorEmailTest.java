package com.albano.edumanager.regras;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GeradorEmailTest {
    private final GeradorEmail ge = new GeradorEmail();

    @Test
    void removeAcentosEEspacosExtras() {
        assertEquals("andre.luiz@student.com", ge.paraAluno("  André   Luiz "));
    }

    @Test
    void professorUsaDominioProprio() {
        assertEquals("joao.silva@edumanager.com", ge.paraProfessor("João Silva"));
    }

    @Test
    void descartaCaracteresEspeciais() {
        assertEquals("maria.oconnor@student.com", ge.paraAluno("Maria O'Connor"));
    }

    @Test
    void nomeVazioGeraUsuarioPadrao() {
        assertEquals("usuario@student.com", ge.paraAluno("   "));
        assertEquals("usuario@student.com", ge.paraAluno(null));
    }

    @Test
    void sufixoVaiAntesDoArroba() {
        assertEquals("ana.lima3@student.com", ge.comSufixo("ana.lima@student.com", 3));
    }
}

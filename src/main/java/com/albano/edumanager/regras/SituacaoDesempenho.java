package com.albano.edumanager.regras;

public enum SituacaoDesempenho {
    OTIMA("Ótima"),
    RAZOAVEL("Razoável"),
    RUIM("Ruim");

    private final String rotulo;

    SituacaoDesempenho(String rotulo) {
        this.rotulo = rotulo;
    }

    public String rotulo() {
        return rotulo;
    }
}

package com.albano.edumanager.servico;

import com.albano.edumanager.regras.SituacaoDesempenho;

public record LinhaDesempenho(int idAluno, String nomeAluno, double media, SituacaoDesempenho situacao) {
}

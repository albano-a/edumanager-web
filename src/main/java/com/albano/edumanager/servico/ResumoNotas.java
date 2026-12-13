package com.albano.edumanager.servico;

import com.albano.edumanager.modelo.Nota;
import com.albano.edumanager.regras.SituacaoDesempenho;
import java.util.List;

public record ResumoNotas(List<Nota> notas, double media, SituacaoDesempenho situacao) {
}

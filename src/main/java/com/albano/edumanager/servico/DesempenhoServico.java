package com.albano.edumanager.servico;

import com.albano.edumanager.regras.CalculadoraDesempenho;
import com.albano.edumanager.repositorio.NotaRepositorio;
import java.util.List;

public class DesempenhoServico {
    private final NotaRepositorio nr;
    private final CalculadoraDesempenho cd;

    public DesempenhoServico(NotaRepositorio nr, CalculadoraDesempenho cd) {
        this.nr = nr;
        this.cd = cd;
    }

    public List<LinhaDesempenho> relatorio() {
        return nr.mediasPorAluno().stream()
                .map(m -> new LinhaDesempenho(m.idAluno(), m.nomeAluno(), m.media(), cd.classificar(m.media())))
                .toList();
    }
}

package com.albano.edumanager.regras;

import com.albano.edumanager.modelo.Nota;
import java.util.List;

public class CalculadoraDesempenho {

    public double media(List<Double> vs) {
        if (vs == null || vs.isEmpty()) {
            return 0;
        }
        double s = 0;
        for (double v : vs) {
            s += v;
        }
        return s / vs.size();
    }

    public double mediaNotas(List<Nota> ns) {
        if (ns == null || ns.isEmpty()) {
            return 0;
        }
        double s = 0;
        for (Nota n : ns) {
            s += n.getValor();
        }
        return s / ns.size();
    }

    public boolean aprovado(double media) {
        return media >= RegrasAcademicas.MEDIA_APROVACAO;
    }

    public SituacaoDesempenho classificar(double media) {
        if (media >= RegrasAcademicas.MEDIA_OTIMA) {
            return SituacaoDesempenho.OTIMA;
        }
        if (media >= RegrasAcademicas.MEDIA_APROVACAO) {
            return SituacaoDesempenho.RAZOAVEL;
        }
        return SituacaoDesempenho.RUIM;
    }
}

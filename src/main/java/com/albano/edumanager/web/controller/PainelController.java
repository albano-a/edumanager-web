package com.albano.edumanager.web.controller;

import com.albano.edumanager.servico.DesempenhoServico;
import com.albano.edumanager.servico.PainelServico;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PainelController {
    private final PainelServico ps;
    private final DesempenhoServico ds;

    public PainelController(PainelServico ps, DesempenhoServico ds) {
        this.ps = ps;
        this.ds = ds;
    }

    @GetMapping("/")
    public String painel(Model m) {
        m.addAttribute("totais", ps.totais());
        m.addAttribute("ultimos", ps.ultimosAlunos());
        m.addAttribute("desempenho", ds.relatorio());
        return "painel/index";
    }
}

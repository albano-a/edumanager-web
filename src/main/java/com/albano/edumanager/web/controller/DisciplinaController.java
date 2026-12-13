package com.albano.edumanager.web.controller;

import com.albano.edumanager.modelo.Disciplina;
import com.albano.edumanager.regras.ValidacaoException;
import com.albano.edumanager.servico.DisciplinaServico;
import com.albano.edumanager.servico.ProfessorServico;
import com.albano.edumanager.web.form.DisciplinaForm;
import java.util.Optional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/disciplinas")
public class DisciplinaController {
    private final DisciplinaServico ds;
    private final ProfessorServico ps;

    public DisciplinaController(DisciplinaServico ds, ProfessorServico ps) {
        this.ds = ds;
        this.ps = ps;
    }

    @GetMapping
    public String listar(Model m) {
        m.addAttribute("disciplinas", ds.listar());
        return "disciplinas/lista";
    }

    @GetMapping("/novo")
    public String novo(Model m) {
        m.addAttribute("form", new DisciplinaForm());
        m.addAttribute("professores", ps.listar());
        return "disciplinas/form";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable int id, Model m, RedirectAttributes ra) {
        Optional<Disciplina> d = ds.buscar(id);
        if (d.isEmpty()) {
            ra.addFlashAttribute("erro", "Disciplina não encontrada.");
            return "redirect:/disciplinas";
        }
        m.addAttribute("form", DisciplinaForm.de(d.get()));
        m.addAttribute("professores", ps.listar());
        return "disciplinas/form";
    }

    @PostMapping
    public String criar(@ModelAttribute("form") DisciplinaForm f, Model m, RedirectAttributes ra) {
        try {
            ds.cadastrar(f.paraDisciplina());
            ra.addFlashAttribute("sucesso", "Disciplina cadastrada com sucesso.");
            return "redirect:/disciplinas";
        } catch (ValidacaoException e) {
            return voltar(m, e);
        }
    }

    @PostMapping("/{id}")
    public String atualizar(@PathVariable int id, @ModelAttribute("form") DisciplinaForm f, Model m,
            RedirectAttributes ra) {
        try {
            f.setId(id);
            ds.atualizar(f.paraDisciplina());
            ra.addFlashAttribute("sucesso", "Disciplina atualizada com sucesso.");
            return "redirect:/disciplinas";
        } catch (ValidacaoException e) {
            return voltar(m, e);
        }
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable int id, RedirectAttributes ra) {
        try {
            ds.excluir(id);
            ra.addFlashAttribute("sucesso", "Disciplina excluída.");
        } catch (ValidacaoException e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/disciplinas";
    }

    private String voltar(Model m, ValidacaoException e) {
        m.addAttribute("erros", e.getErros());
        m.addAttribute("professores", ps.listar());
        return "disciplinas/form";
    }
}

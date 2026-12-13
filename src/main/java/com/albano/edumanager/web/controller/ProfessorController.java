package com.albano.edumanager.web.controller;

import com.albano.edumanager.modelo.Professor;
import com.albano.edumanager.regras.ValidacaoException;
import com.albano.edumanager.servico.ProfessorServico;
import com.albano.edumanager.web.form.ProfessorForm;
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
@RequestMapping("/professores")
public class ProfessorController {
    private final ProfessorServico ps;

    public ProfessorController(ProfessorServico ps) {
        this.ps = ps;
    }

    @GetMapping
    public String listar(Model m) {
        m.addAttribute("professores", ps.listar());
        return "professores/lista";
    }

    @GetMapping("/novo")
    public String novo(Model m) {
        m.addAttribute("form", new ProfessorForm());
        return "professores/form";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable int id, Model m, RedirectAttributes ra) {
        Optional<Professor> p = ps.buscar(id);
        if (p.isEmpty()) {
            ra.addFlashAttribute("erro", "Professor não encontrado.");
            return "redirect:/professores";
        }
        m.addAttribute("form", ProfessorForm.de(p.get()));
        return "professores/form";
    }

    @PostMapping
    public String criar(@ModelAttribute("form") ProfessorForm f, Model m, RedirectAttributes ra) {
        try {
            ps.cadastrar(f.paraProfessor());
            ra.addFlashAttribute("sucesso", "Professor cadastrado com sucesso.");
            return "redirect:/professores";
        } catch (ValidacaoException e) {
            m.addAttribute("erros", e.getErros());
            return "professores/form";
        }
    }

    @PostMapping("/{id}")
    public String atualizar(@PathVariable int id, @ModelAttribute("form") ProfessorForm f, Model m,
            RedirectAttributes ra) {
        try {
            f.setId(id);
            ps.atualizar(f.paraProfessor());
            ra.addFlashAttribute("sucesso", "Professor atualizado com sucesso.");
            return "redirect:/professores";
        } catch (ValidacaoException e) {
            m.addAttribute("erros", e.getErros());
            return "professores/form";
        }
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable int id, RedirectAttributes ra) {
        try {
            ps.excluir(id);
            ra.addFlashAttribute("sucesso", "Professor excluído.");
        } catch (ValidacaoException e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/professores";
    }
}

package com.albano.edumanager.web.controller;

import com.albano.edumanager.modelo.Aluno;
import com.albano.edumanager.regras.ValidacaoException;
import com.albano.edumanager.servico.AlunoServico;
import com.albano.edumanager.servico.TurmaServico;
import com.albano.edumanager.web.form.AlunoForm;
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
@RequestMapping("/alunos")
public class AlunoController {
    private final AlunoServico as;
    private final TurmaServico ts;

    public AlunoController(AlunoServico as, TurmaServico ts) {
        this.as = as;
        this.ts = ts;
    }

    @GetMapping
    public String listar(Model m) {
        m.addAttribute("alunos", as.listar());
        return "alunos/lista";
    }

    @GetMapping("/novo")
    public String novo(Model m) {
        m.addAttribute("form", new AlunoForm());
        m.addAttribute("turmas", ts.listar());
        return "alunos/form";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable int id, Model m, RedirectAttributes ra) {
        Optional<Aluno> a = as.buscar(id);
        if (a.isEmpty()) {
            ra.addFlashAttribute("erro", "Aluno não encontrado.");
            return "redirect:/alunos";
        }
        m.addAttribute("form", AlunoForm.de(a.get()));
        m.addAttribute("turmas", ts.listar());
        return "alunos/form";
    }

    @PostMapping
    public String criar(@ModelAttribute("form") AlunoForm f, Model m, RedirectAttributes ra) {
        try {
            as.cadastrar(f.paraAluno());
            ra.addFlashAttribute("sucesso", "Aluno cadastrado com sucesso.");
            return "redirect:/alunos";
        } catch (ValidacaoException e) {
            return voltar(m, e);
        }
    }

    @PostMapping("/{id}")
    public String atualizar(@PathVariable int id, @ModelAttribute("form") AlunoForm f, Model m,
            RedirectAttributes ra) {
        try {
            f.setId(id);
            as.atualizar(f.paraAluno());
            ra.addFlashAttribute("sucesso", "Aluno atualizado com sucesso.");
            return "redirect:/alunos";
        } catch (ValidacaoException e) {
            return voltar(m, e);
        }
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable int id, RedirectAttributes ra) {
        try {
            as.excluir(id);
            ra.addFlashAttribute("sucesso", "Aluno excluído.");
        } catch (ValidacaoException e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/alunos";
    }

    private String voltar(Model m, ValidacaoException e) {
        m.addAttribute("erros", e.getErros());
        m.addAttribute("turmas", ts.listar());
        return "alunos/form";
    }
}

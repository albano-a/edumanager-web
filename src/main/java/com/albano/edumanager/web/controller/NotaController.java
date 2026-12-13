package com.albano.edumanager.web.controller;

import com.albano.edumanager.modelo.Aluno;
import com.albano.edumanager.regras.ValidacaoException;
import com.albano.edumanager.servico.AlunoServico;
import com.albano.edumanager.servico.DisciplinaServico;
import com.albano.edumanager.servico.NotaServico;
import com.albano.edumanager.web.form.NotaForm;
import java.util.Optional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/notas")
public class NotaController {
    private final NotaServico ns;
    private final AlunoServico as;
    private final DisciplinaServico ds;

    public NotaController(NotaServico ns, AlunoServico as, DisciplinaServico ds) {
        this.ns = ns;
        this.as = as;
        this.ds = ds;
    }

    @GetMapping
    public String consultar(@RequestParam(required = false) Integer idAluno, Model m) {
        m.addAttribute("alunos", as.listar());
        if (idAluno != null) {
            Optional<Aluno> a = as.buscar(idAluno);
            if (a.isPresent()) {
                m.addAttribute("aluno", a.get());
                m.addAttribute("resumo", ns.resumo(idAluno));
            } else {
                m.addAttribute("erro", "Aluno não encontrado.");
            }
        }
        return "notas/lista";
    }

    @GetMapping("/nova")
    public String nova(@RequestParam(required = false) String idAluno, Model m) {
        NotaForm f = new NotaForm();
        f.setIdAluno(idAluno);
        m.addAttribute("form", f);
        listas(m);
        return "notas/form";
    }

    @PostMapping
    public String lancar(@ModelAttribute("form") NotaForm f, Model m, RedirectAttributes ra) {
        try {
            ns.lancar(f.alunoId(), f.disciplinaId(), f.bimestreNum(), f.valorNum());
            ra.addFlashAttribute("sucesso", "Nota lançada com sucesso.");
            return "redirect:/notas?idAluno=" + f.alunoId();
        } catch (ValidacaoException e) {
            m.addAttribute("erros", e.getErros());
            listas(m);
            return "notas/form";
        }
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable int id, @RequestParam int idAluno, RedirectAttributes ra) {
        try {
            ns.excluir(id);
            ra.addFlashAttribute("sucesso", "Nota excluída.");
        } catch (ValidacaoException e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/notas?idAluno=" + idAluno;
    }

    private void listas(Model m) {
        m.addAttribute("alunos", as.listar());
        m.addAttribute("disciplinas", ds.listar());
    }
}

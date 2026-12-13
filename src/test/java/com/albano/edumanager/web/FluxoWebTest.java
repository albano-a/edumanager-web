package com.albano.edumanager.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("teste")
@Import(ConfiguracaoTeste.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class FluxoWebTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @Order(1)
    void painelCarregaComTotaisIniciais() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk()).andExpect(view().name("painel/index"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Alunos cadastrados")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("id=\"tot-turmas\">2<")));
    }

    @Test
    @Order(2)
    void listaDeAlunosIniciaVazia() throws Exception {
        mvc.perform(get("/alunos")).andExpect(status().isOk()).andExpect(view().name("alunos/lista"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Novo aluno")));
    }

    @Test
    @Order(3)
    void cadastroInvalidoVoltaAoFormularioComErrosEDadosPreservados() throws Exception {
        mvc.perform(post("/alunos").param("nome", "").param("dataNascimento", "2030-01-01").param("idTurma", "1")
                .param("cpf", "123"))
                .andExpect(status().isOk()).andExpect(view().name("alunos/form"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Nome é obrigatório.")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("não pode estar no futuro")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("CPF deve ter 11 dígitos.")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("value=\"2030-01-01\"")));
    }

    @Test
    @Order(4)
    void dataComFormatoInvalidoGeraMensagemAmigavel() throws Exception {
        mvc.perform(post("/alunos").param("nome", "Ana Souza").param("dataNascimento", "31/12/2008")
                .param("idTurma", "1"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Data de nascimento inválida.")));
    }

    @Test
    @Order(5)
    void cadastroValidoRedirecionaEAparecenaLista() throws Exception {
        mvc.perform(post("/alunos").param("nome", "Ana Souza").param("dataNascimento", "2008-03-12")
                .param("idTurma", "1").param("cpf", "12345678901").param("telefone", "11999990001"))
                .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/alunos"));
        mvc.perform(get("/alunos")).andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Ana Souza")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("12/03/2008")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("11999990001")));
    }

    @Test
    @Order(6)
    void cpfDuplicadoEhRecusado() throws Exception {
        mvc.perform(post("/alunos").param("nome", "Bruno Lima").param("dataNascimento", "2008-07-25")
                .param("idTurma", "1").param("cpf", "12345678901"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("CPF já cadastrado.")));
    }

    @Test
    @Order(7)
    void edicaoMostraDadosAtuaisEAtualizaSemPerderCpf() throws Exception {
        mvc.perform(get("/alunos/1/editar")).andExpect(status().isOk()).andExpect(view().name("alunos/form"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("value=\"Ana Souza\"")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("value=\"12345678901\"")));
        mvc.perform(post("/alunos/1").param("nome", "Ana Souza Lima").param("dataNascimento", "2008-03-12")
                .param("idTurma", "2").param("cpf", "12345678901").param("telefone", "11999990001"))
                .andExpect(status().is3xxRedirection());
        mvc.perform(get("/alunos")).andExpect(content().string(org.hamcrest.Matchers.containsString("Ana Souza Lima")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("1B")));
    }

    @Test
    @Order(8)
    void edicaoDeAlunoInexistenteRedirecionaComErro() throws Exception {
        mvc.perform(get("/alunos/999/editar")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/alunos"));
    }

    @Test
    @Order(9)
    void professorEDisciplinaCadastramESaoListados() throws Exception {
        mvc.perform(post("/professores").param("nome", "Helena Costa").param("especialidade", "Português")
                .param("telefone", "11988880002")).andExpect(status().is3xxRedirection());
        mvc.perform(get("/professores")).andExpect(content().string(org.hamcrest.Matchers.containsString("Helena Costa")));
        mvc.perform(post("/disciplinas").param("nome", "Português I").param("idProfessor", "2").param("cargaHoraria", "80"))
                .andExpect(status().is3xxRedirection());
        mvc.perform(get("/disciplinas")).andExpect(content().string(org.hamcrest.Matchers.containsString("Português I")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Helena Costa")));
    }

    @Test
    @Order(10)
    void disciplinaSemProfessorOuComCargaZeroEhRecusada() throws Exception {
        mvc.perform(post("/disciplinas").param("nome", "Física").param("idProfessor", "").param("cargaHoraria", "0"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Carga horária deve ser maior que zero.")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Professor é obrigatório.")));
    }

    @Test
    @Order(11)
    void lancamentoDeNotasCalculaMediaESituacao() throws Exception {
        mvc.perform(post("/notas").param("idAluno", "1").param("idDisciplina", "1").param("bimestre", "1")
                .param("valor", "8,5")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/notas?idAluno=1"));
        mvc.perform(post("/notas").param("idAluno", "1").param("idDisciplina", "1").param("bimestre", "2")
                .param("valor", "9.5")).andExpect(status().is3xxRedirection());
        mvc.perform(get("/notas").param("idAluno", "1")).andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("id=\"media\">9,0<")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Ótima")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("8,5")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("<td>Matemática I</td>")));
    }

    @Test
    @Order(12)
    void notaInvalidaOuRepetidaEhRecusada() throws Exception {
        mvc.perform(post("/notas").param("idAluno", "1").param("idDisciplina", "1").param("bimestre", "3")
                .param("valor", "11")).andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Nota deve estar entre 0 e 10.")));
        mvc.perform(post("/notas").param("idAluno", "1").param("idDisciplina", "1").param("bimestre", "5")
                .param("valor", "7")).andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Bimestre deve estar entre 1 e 4.")));
        mvc.perform(post("/notas").param("idAluno", "1").param("idDisciplina", "1").param("bimestre", "1")
                .param("valor", "7")).andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Já existe nota lançada")));
        mvc.perform(post("/notas").param("idAluno", "1").param("idDisciplina", "1").param("bimestre", "3")
                .param("valor", "abc")).andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Nota inválida.")));
    }

    @Test
    @Order(13)
    void painelMostraDesempenhoDosAlunos() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Ótima")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("id=\"tot-alunos\">1<")));
    }

    @Test
    @Order(14)
    void exclusaoDeNotaEDeAlunoFunciona() throws Exception {
        mvc.perform(post("/notas/1/excluir").param("idAluno", "1")).andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/notas?idAluno=1"));
        mvc.perform(get("/notas").param("idAluno", "1"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("id=\"media\">9,5<")));
        mvc.perform(post("/alunos/1/excluir")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/alunos"));
        mvc.perform(get("/alunos")).andExpect(content().string(org.hamcrest.Matchers.not(org.hamcrest.Matchers.containsString("Ana Souza Lima"))));
    }

    @Test
    @Order(15)
    void consultaDeNotasDeAlunoInexistenteMostraAviso() throws Exception {
        mvc.perform(get("/notas").param("idAluno", "999")).andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Aluno não encontrado.")));
    }

    @Test
    @Order(16)
    void recursosEstaticosSaoServidos() throws Exception {
        mvc.perform(get("/css/estilo.css")).andExpect(status().isOk());
        mvc.perform(get("/js/validacoes.js")).andExpect(status().isOk());
    }
}

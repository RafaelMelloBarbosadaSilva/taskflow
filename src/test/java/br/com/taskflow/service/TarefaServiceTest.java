package br.com.taskflow.service;

import br.com.taskflow.exception.RecursoNaoEncontradoException;
import br.com.taskflow.exception.RegraDeNegocioException;
import br.com.taskflow.model.Tarefa;
import br.com.taskflow.repository.TarefaRepository;
import br.com.taskflow.repository.TarefaRepositoryMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TarefaServiceTest {

    private TarefaService service;

    @BeforeEach
    void setup() {
        TarefaRepository repository = new TarefaRepositoryMemoria();
        service = new TarefaService(repository);
    }

    // TESTES DE SUCESSO 10

    @Test
    void deveCriarTarefaComSucesso() {
        Tarefa tarefa = service.criarTarefa("Estudar", "CI/CD");

        assertNotNull(tarefa);
        assertEquals("Estudar", tarefa.getTitulo());
        assertFalse(tarefa.isConcluida());
    }

    @Test
    void deveListarTarefas() {
        service.criarTarefa("T1", "Desc");

        List<Tarefa> lista = service.listarTarefas();

        assertEquals(1, lista.size());
    }

    @Test
    void deveBuscarTarefaPorId() {
        Tarefa tarefa = service.criarTarefa("T1", "Desc");

        Tarefa encontrada = service.buscarTarefaPorId(tarefa.getId());

        assertEquals(tarefa.getId(), encontrada.getId());
    }

    @Test
    void deveAtualizarTarefa() {
        Tarefa tarefa = service.criarTarefa("T1", "Desc");

        Tarefa atualizada = service.atualizarTarefa(tarefa.getId(), "Novo", "Nova desc");

        assertEquals("Novo", atualizada.getTitulo());
    }

    @Test
    void deveConcluirTarefa() {
        Tarefa tarefa = service.criarTarefa("T1", "Desc");

        Tarefa concluida = service.concluirTarefa(tarefa.getId());

        assertTrue(concluida.isConcluida());
    }

    @Test
    void deveRemoverTarefa() {
        Tarefa tarefa = service.criarTarefa("T1", "Desc");

        service.removerTarefa(tarefa.getId());

        assertEquals(0, service.listarTarefas().size());
    }

    @Test
    void deveCriarMultiplasTarefas() {
        service.criarTarefa("T1", "Desc");
        service.criarTarefa("T2", "Desc");

        assertEquals(2, service.listarTarefas().size());
    }

    @Test
    void deveManterDescricao() {
        Tarefa tarefa = service.criarTarefa("Titulo", "Minha descrição");

        assertEquals("Minha descrição", tarefa.getDescricao());
    }

    @Test
    void deveAtualizarDescricao() {
        Tarefa tarefa = service.criarTarefa("T1", "Desc");

        Tarefa atualizada = service.atualizarTarefa(tarefa.getId(), "T1", "Nova");

        assertEquals("Nova", atualizada.getDescricao());
    }

    @Test
    void deveCriarTarefaComTrimNoTitulo() {
        Tarefa tarefa = service.criarTarefa("  Teste  ", "Desc");

        assertEquals("Teste", tarefa.getTitulo());
    }

    // TESTES DE ERRO 10

    @Test
    void naoDeveCriarTarefaSemTitulo() {
        assertThrows(RegraDeNegocioException.class,
                () -> service.criarTarefa(null, "Desc"));
    }

    @Test
    void naoDeveCriarTarefaComTituloVazio() {
        assertThrows(RegraDeNegocioException.class,
                () -> service.criarTarefa("   ", "Desc"));
    }

    @Test
    void naoDeveBuscarTarefaInexistente() {
        assertThrows(RecursoNaoEncontradoException.class,
                () -> service.buscarTarefaPorId(999));
    }

    @Test
    void naoDeveAtualizarTarefaInexistente() {
        assertThrows(RecursoNaoEncontradoException.class,
                () -> service.atualizarTarefa(999, "Novo", "Desc"));
    }

    @Test
    void naoDeveAtualizarComTituloInvalido() {
        Tarefa tarefa = service.criarTarefa("T1", "Desc");

        assertThrows(RegraDeNegocioException.class,
                () -> service.atualizarTarefa(tarefa.getId(), " ", "Desc"));
    }

    @Test
    void naoDeveConcluirTarefaInexistente() {
        assertThrows(RecursoNaoEncontradoException.class,
                () -> service.concluirTarefa(999));
    }

    @Test
    void naoDeveConcluirTarefaJaConcluida() {
        Tarefa tarefa = service.criarTarefa("T1", "Desc");
        service.concluirTarefa(tarefa.getId());

        assertThrows(RegraDeNegocioException.class,
                () -> service.concluirTarefa(tarefa.getId()));
    }

    @Test
    void naoDeveRemoverTarefaInexistente() {
        assertThrows(RecursoNaoEncontradoException.class,
                () -> service.removerTarefa(999));
    }

    @Test
    void naoDeveAceitarTituloNullNaAtualizacao() {
        Tarefa tarefa = service.criarTarefa("T1", "Desc");

        assertThrows(RegraDeNegocioException.class,
                () -> service.atualizarTarefa(tarefa.getId(), null, "Desc"));
    }

    @Test
    void deveLancarErroAoBuscarAposRemocao() {
        Tarefa tarefa = service.criarTarefa("T1", "Desc");

        service.removerTarefa(tarefa.getId());

        assertThrows(RecursoNaoEncontradoException.class,
                () -> service.buscarTarefaPorId(tarefa.getId()));
    }
}
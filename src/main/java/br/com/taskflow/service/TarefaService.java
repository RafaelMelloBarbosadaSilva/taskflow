package br.com.taskflow.service;

import br.com.taskflow.exception.RecursoNaoEncontradoException;
import br.com.taskflow.exception.RegraDeNegocioException;
import br.com.taskflow.model.Tarefa;
import br.com.taskflow.repository.TarefaRepository;

import java.util.List;

public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public Tarefa criarTarefa(String titulo, String descricao) {
        validarTitulo(titulo);

        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(titulo.trim());
        tarefa.setDescricao(descricao);
        tarefa.setConcluida(false);

        return tarefaRepository.salvar(tarefa);
    }

    public List<Tarefa> listarTarefas() {
        return tarefaRepository.listarTodas();
    }

    public Tarefa buscarTarefaPorId(int id) {
        return tarefaRepository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa não encontrada."));
    }

    public Tarefa atualizarTarefa(int id, String novoTitulo, String novaDescricao) {
        validarTitulo(novoTitulo);

        Tarefa tarefa = tarefaRepository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa não encontrada."));

        tarefa.setTitulo(novoTitulo.trim());
        tarefa.setDescricao(novaDescricao);

        return tarefaRepository.salvar(tarefa);
    }

    public Tarefa concluirTarefa(int id) {
        Tarefa tarefa = tarefaRepository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa não encontrada."));

        if (tarefa.isConcluida()) {
            throw new RegraDeNegocioException("A tarefa já está concluída.");
        }

        tarefa.setConcluida(true);

        return tarefaRepository.salvar(tarefa);
    }

    public void removerTarefa(int id) {
        Tarefa tarefa = tarefaRepository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa não encontrada."));

        tarefaRepository.remover(tarefa.getId());
    }

    private void validarTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new RegraDeNegocioException("O título é obrigatório.");
        }
    }
}
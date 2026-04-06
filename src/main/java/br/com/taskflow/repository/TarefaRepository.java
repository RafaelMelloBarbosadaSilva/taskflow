package br.com.taskflow.repository;

import br.com.taskflow.model.Tarefa;

import java.util.List;
import java.util.Optional;

public interface TarefaRepository {

    Tarefa salvar(Tarefa tarefa);

    List<Tarefa> listarTodas();

    Optional<Tarefa> buscarPorId(int id);

    void remover(int id);
}
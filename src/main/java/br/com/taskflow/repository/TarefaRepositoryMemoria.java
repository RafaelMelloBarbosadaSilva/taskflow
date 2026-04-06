package br.com.taskflow.repository;

import br.com.taskflow.model.Tarefa;

import java.util.*;

public class TarefaRepositoryMemoria implements TarefaRepository {

    private final Map<Integer, Tarefa> banco = new HashMap<>();
    private int contadorId = 1;

    @Override
    public Tarefa salvar(Tarefa tarefa) {
        if (tarefa.getId() == 0) {
            tarefa.setId(contadorId++);
        }
        banco.put(tarefa.getId(), tarefa);
        return tarefa;
    }

    @Override
    public List<Tarefa> listarTodas() {
        return new ArrayList<>(banco.values());
    }

    @Override
    public Optional<Tarefa> buscarPorId(int id) {
        return Optional.ofNullable(banco.get(id));
    }

    @Override
    public void remover(int id) {
        banco.remove(id);
    }
}
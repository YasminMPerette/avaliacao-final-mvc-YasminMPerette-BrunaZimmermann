package model;

import java.util.*;

public class TarefaRepositoryMemoria implements TarefaRepository {
    private final Map<Integer, Tarefa> banco = new LinkedHashMap<>();
    private int proximoId = 1;

    public int novoId() { return proximoId++; }

    @Override
    public Tarefa salvar(Tarefa t) {
        banco.put(t.getId(), t);
        return t;
    }

    @Override
    public Optional<Tarefa> porId(int id) {
        return Optional.ofNullable(banco.get(id));
    }

    @Override
    public List<Tarefa> todas() {
        return new ArrayList<>(banco.values());
    }

    @Override
    public void atualizar(Tarefa t) {
        banco.put(t.getId(), t);
    }
}

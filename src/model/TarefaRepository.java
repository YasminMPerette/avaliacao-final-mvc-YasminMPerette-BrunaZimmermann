package model;

import java.util.List;
import java.util.Optional;

public interface TarefaRepository {
    Tarefa salvar(Tarefa t);
    Optional<Tarefa> porId(int id);
    List<Tarefa> todas();
    void atualizar(Tarefa t);
}
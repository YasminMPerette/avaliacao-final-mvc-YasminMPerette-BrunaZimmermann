package patterns.structural;

import model.Tarefa;
import model.TarefaRepository;

import java.util.List;
import java.util.Optional;

public class LoggingRepositoryDecorator implements TarefaRepository {
    private final TarefaRepository alvo;

    public LoggingRepositoryDecorator(TarefaRepository alvo) {
        this.alvo = alvo;
    }

    @Override
    public Tarefa salvar(Tarefa t) {
        System.out.println("Salvando tarefa: " + t.getTitulo());
        return alvo.salvar(t);
    }

    @Override
    public Optional<Tarefa> porId(int id) {
        System.out.println("Buscando por id: " + id);
        return alvo.porId(id);
    }

    @Override
    public List<Tarefa> todas() {
        System.out.println("Listando todas as tarefas");
        return alvo.todas();
    }

    @Override
    public void atualizar(Tarefa t) {
        System.out.println("Atualizando tarefa #" + t.getId());
        alvo.atualizar(t);
    }
}

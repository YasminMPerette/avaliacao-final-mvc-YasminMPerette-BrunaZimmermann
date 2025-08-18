package controller;

import model.*;
import view.ConsoleView;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TaskController {
    private final TarefaRepository repo;
    private final TarefaFactory factory;
    private final ConsoleView view;

    public TaskController(TarefaRepository repo, TarefaFactory factory, ConsoleView view) {
        this.repo = repo;
        this.factory = factory;
        this.view = view;
    }

    public void criarTarefa() {
        try {
            String titulo = view.perguntar("Título: ");
            String descricao = view.perguntarOpcional("Descrição: ");
            String prazoISO = view.perguntar("Prazo (yyyy-MM-dd): ");
            String prioridade = view.perguntar("Prioridade (BAIXA, MEDIA, ALTA): ");

            int id = ((model.TarefaRepositoryMemoria)desembrulhar(repo)).novoId();
            Tarefa t = factory.criar(id, titulo, descricao, prazoISO, prioridade);
            repo.salvar(t);
            view.info("Tarefa criada com sucesso: " + t);
        } catch (Exception e) {
            view.erro(e.getMessage());
        }
    }

    public void listarTodas() {
        List<Tarefa> lista = repo.todas().stream()
                .sorted(Comparator.comparing(Tarefa::isConcluida)
                        .thenComparing(Tarefa::getPrazo))
                .collect(Collectors.toList());
        view.listar(lista, "Todas as tarefas");
    }

    public void marcarConcluida() {
        int id = view.perguntarInt("Informe o id da tarefa: ");
        repo.porId(id).ifPresentOrElse(t -> {
            if (t.isConcluida()) {
                view.info("Essa tarefa já está concluída.");
            } else {
                t.setConcluida(true);
                repo.atualizar(t);
                view.info("Tarefa marcada como concluída.");
            }
        }, () -> view.erro("Tarefa não encontrada."));
    }

    public void listarVencidas() {
        LocalDate hoje = LocalDate.now();
        List<Tarefa> vencidas = repo.todas().stream()
                .filter(t -> t.estaVencida(hoje))
                .sorted(Comparator.comparing(Tarefa::getPrazo))
                .collect(Collectors.toList());
        view.listar(vencidas, "Tarefas vencidas (prazo < hoje)");
    }

    public void filtrarPorPrioridade() {
        String p = view.perguntar("Prioridade para filtrar (BAIXA, MEDIA, ALTA): ");
        try {
            Prioridade alvo = Prioridade.fromString(p);
            List<Tarefa> filtradas = repo.todas().stream()
                    .filter(t -> t.getPrioridade() == alvo)
                    .collect(Collectors.toList());
            view.listar(filtradas, "Tarefas com prioridade " + alvo);
        } catch (Exception e) {
            view.erro(e.getMessage());
        }
    }

    private TarefaRepository desembrulhar(TarefaRepository r) {
        if (r instanceof model.TarefaRepositoryMemoria) return r;
        try {
            var field = r.getClass().getDeclaredField("alvo");
            field.setAccessible(true);
            Object inner = field.get(r);
            return (TarefaRepository) inner;
        } catch (Exception e) {
            throw new IllegalStateException("Não foi possível acessar o repositório interno.");
        }
    }
}

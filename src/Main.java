import controller.TaskController;
import model.TarefaFactory;
import model.TarefaRepository;
import model.TarefaRepositoryMemoria;
import patterns.behavioral.Command;
import patterns.structural.LoggingRepositoryDecorator;
import view.ConsoleView;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        TarefaRepositoryMemoria base = new TarefaRepositoryMemoria();
        TarefaRepository repoComLog = new LoggingRepositoryDecorator(base);

        TarefaFactory factory = new TarefaFactory();

        ConsoleView view = new ConsoleView();
        TaskController controller = new TaskController(repoComLog, factory, view);

        Map<String, Command> comandos = new HashMap<>();
        comandos.put("1", controller::criarTarefa);
        comandos.put("2", controller::listarTodas);
        comandos.put("3", controller::marcarConcluida);
        comandos.put("4", controller::listarVencidas);
        comandos.put("5", controller::filtrarPorPrioridade);

        boolean rodando = true;
        while (rodando) {
            view.menu();
            String op = new java.util.Scanner(System.in).nextLine().trim();
            if (op.equals("0")) {
                rodando = false;
                System.out.println("Saindo...");
            } else {
                Command c = comandos.get(op);
                if (c == null) {
                    System.out.println("Opção inválida.");
                } else {
                    try {
                        c.execute();
                    } catch (Exception e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                }
            }
        }
    }
}


package view;

import model.Tarefa;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private final Scanner in = new Scanner(System.in);

    public void titulo(String t) { System.out.println("\n== " + t + " =="); }
    public void info(String m) { System.out.println(m); }
    public void erro(String m) { System.out.println("Erro: " + m); }

    public String perguntar(String label) {
        System.out.print(label);
        return in.nextLine();
    }

    public String perguntarOpcional(String label) {
        System.out.print(label);
        return in.nextLine();
    }

    public int perguntarInt(String label) {
        System.out.print(label);
        String raw = in.nextLine();
        try { return Integer.parseInt(raw.trim()); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("Número inválido."); }
    }

    public void listar(List<Tarefa> tarefas, String tituloLista) {
        titulo(tituloLista);
        if (tarefas.isEmpty()) {
            System.out.println("(vazio)");
        } else {
            tarefas.forEach(t -> System.out.println(" - " + t));
        }
    }

    public void menu() {
        System.out.println("MENU");
        System.out.println("1) Criar tarefa");
        System.out.println("2) Listar todas as tarefas");
        System.out.println("3) Marcar como concluída");
        System.out.println("4) Listar tarefas vencidas");
        System.out.println("5) Filtrar por prioridade");
        System.out.println("0) Sair");
        System.out.print("Escolha: ");
    }
}

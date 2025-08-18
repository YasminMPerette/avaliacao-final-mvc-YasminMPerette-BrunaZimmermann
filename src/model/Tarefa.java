package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Tarefa {
    private final int id;
    private String titulo;
    private String descricao;
    private LocalDate prazo;
    private Prioridade prioridade;
    private boolean concluida;

    public Tarefa(int id, String titulo, String descricao, LocalDate prazo, Prioridade prioridade) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.prazo = prazo;
        this.prioridade = prioridade;
        this.concluida = false;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public LocalDate getPrazo() { return prazo; }
    public Prioridade getPrioridade() { return prioridade; }
    public boolean isConcluida() { return concluida; }

    public void setConcluida(boolean concluida) { this.concluida = concluida; }

    public boolean estaVencida(LocalDate hoje) {
        return !concluida && prazo.isBefore(hoje);
    }

    @Override
    public String toString() {
        String data = prazo.format(DateTimeFormatter.ISO_LOCAL_DATE);
        return String.format("#%d [%s] %s (prazo: %s) %s%s",
                id, prioridade, titulo, data, concluida ? "Concluída" : "Pendente",
                (descricao == null || descricao.isBlank()) ? "" : " — " + descricao);
    }
}

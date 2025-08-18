package model;

import utils.Validadores;
import java.time.LocalDate;

public class TarefaFactory {

    // Factory Method: centraliza criação + validação
    public Tarefa criar(int novoId, String titulo, String descricao, String prazoISO, String prioridadeStr) {
        String tituloOk = Validadores.titulo(titulo);
        LocalDate prazo = Validadores.dataISO(prazoISO);
        Prioridade prioridade = Prioridade.fromString(prioridadeStr);
        return new Tarefa(novoId, tituloOk, descricao == null ? "" : descricao.trim(), prazo, prioridade);
    }
}


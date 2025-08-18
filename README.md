1. Qual arquitetura foi escolhida (MVC, MVP ou MVVM):
   
    Escolhemos o MVC

Model: Tarefa, Prioridade, TarefaRepository, TarefaFactory
View: ConsoleView com prints e inputs no console
Controller: TaskController coordena regras de negócio

2. Quais padrões foram aplicados (explicar onde e por quê)
    
    Padrões aplicados:
    Criação — Factory Método: TarefaFactory centraliza criação e validação de tarefas
    Estrutural — Decorator: LoggingRepositoryDecorator adiciona logs às operações do repositório sem alterar TarefaRepositoryMemoria.
    Comportamental — Command: Command mapeia opções do menu para ações executáveis como: criar, listar, marcar concluída.

Funcionalidades obrigatórias implementadas:
    Criar tarefas com título, descrição, prazo, prioridade
    Listar todas as tarefas
    Marcar tarefa como concluída
    Listar vencidas (prazo < hoje e não concluídas)
    Filtrar por prioridade (BAIXA, MEDIA, ALTA)
    
Validações: 
    título obrigatório
    data no formato yyyy-MM-dd
    prioridade válida

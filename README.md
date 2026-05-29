# ED2 — Grafos direcionados

Repositório de tarefas práticas sobre digrafos (grafos direcionados) para
a disciplina de Estruturas de Dados II. Baseado em *Algorithms, 4th Edition*
de Sedgewick & Wayne.


## Como compilar e rodar

Requer **JDK 21**. Sem Maven/Gradle — compila com `javac` direto:

```bash
javac -d classes -sourcepath src $(find src -name "*.java")
```

Para rodar uma classe (a partir da raiz do repositório, para que arquivos
de dados sejam encontrados):

```bash
java -cp classes tarefas.DirectedCycle tinyDG.txt
java -ea -cp classes tarefas.KosarajuSharirSCC tinyDG.txt
```

A flag `-ea` habilita asserts; é necessária para a auto-validação do
`KosarajuSharirSCC` rodar.

## Organização do código

```
src/
├── base/         # Digraph, Bag, Stack, In   (estrutura de base; não mexer)
├── breadth/      # BFS dirigido, Queue        (não mexer)
├── depth/        # DirectedDFS                (não mexer)
├── topsort/      # DepthFirstOrder, EdgeWeightedDigraph, DirectedEdge (não mexer)
├── exercise/     # TransitiveClosure          (apoio; não mexer)
└── tarefas/      # <— aqui você completa os esqueletos
```

## As tarefas

São **duas tarefas grandes**, cada uma um mini-projeto:

1. [**Tarefa 1 — Planejamento e dependências (DAGs)**](tarefas/T1-planejamento-dags.md)
   Implementar `DirectedCycle`, `TopologicalSort` e `AcyclicLP` (caminho
   crítico em DAG ponderado). Modelar um sistema real de dependências.

2. [**Tarefa 2 — Estrutura de redes (SCCs)**](tarefas/T2-estrutura-de-redes.md)
   Implementar `KosarajuSharirSCC` e `SCCCondensation` (DAG das
   componentes fortemente conexas). Analisar uma rede direcionada real.

**A T2 reusa `TopologicalSort` da T1.** Faça as tarefas em ordem.

## Caderno de Apropriação (50% da nota)

Cada tarefa exige um **Caderno de Apropriação** em
`tarefas/T<N>-cadernos/<usuario>.md`. Esse documento mostra que **você
fez a tarefa** — com dataset autoral, trace manuscrito, counterexample
original e defesa por escrito.

Leia as regras completas em [`CADERNO-DE-APROPRIACAO.md`](CADERNO-DE-APROPRIACAO.md)
antes de começar. Use [`tarefas/caderno-template.md`](tarefas/caderno-template.md)
como ponto de partida.

## Sobre uso de IA

Você pode usar IA como apoio (tirar dúvidas, depurar, pedir explicações
de conceitos). O Caderno foi desenhado para tornar delegação total
**custosa e detectável**, a expectativa é que você
aprenda fazendo. Leia o `CADERNO-DE-APROPRIACAO.md` antes de começar.

## Estrutura de entrega por aluno

```
src/tarefas/                    # seus arquivos .java completos
data/<usuario>-T<N>.txt         # seu dataset
data/<usuario>-T<N>-mapeamento.md  # (T2) mapeamento ID → entidade real
data/<usuario>-T<N>-counterexample.txt  # input do counterexample
data/<usuario>-T<N>-trace.txt  # subgrafo do trace manuscrito
tarefas/T<N>-cadernos/<usuario>.md  # Caderno
tarefas/T<N>-cadernos/<usuario>-trace.{jpg,png}  # imagem do trace (foto ou PNG do Excalidraw)
```

## Datasets de referência

- `tinyDG.txt` — digrafo do livro, 13 vértices, com ciclos.
- `tinyDAG.txt` — DAG do livro, 13 vértices, sem ciclos.
- `data/exemplo-curriculo.txt` — DAG didático pequeno.
- `data/exemplo-deps.txt` — DAG ponderado didático (formato com pesos).

Use-os para testar sua implementação **antes** de aplicar sobre seu
próprio dataset.

# Tarefa 1 — Planejamento e dependências em DAGs

> **Tema:** modelar um sistema real de dependências como um digrafo
> ponderado e responder: *quando esse sistema acaba e o que é gargalo?*

Esta é uma tarefa grande, dividida em **três entregas algorítmicas** que se
encaixam em um único mini-projeto, mais um **Caderno de Apropriação**
(ver `CADERNO-DE-APROPRIACAO.md`).

A nota da tarefa é dividida assim:

| Componente                              | Peso |
|------------------------------------------|------|
| Código de `DirectedCycle`                | 10%  |
| Código de `TopologicalSort`              | 10%  |
| Código de `AcyclicLP`                    | 15%  |
| Dataset autoral em `data/`               | 15%  |
| Caderno de Apropriação                   | 50%  |

> **O Caderno vale metade da nota.** Mesmo que o seu código
> funcione perfeitamente, se o Caderno for genérico ou estiver incompleto,
> a tarefa não atinge média.

---

## 1. Algoritmos a implementar

Em `src/tarefas/`, complete os esqueletos:

### 1.1. `DirectedCycle.java`

Detecta um ciclo direcionado em um `Digraph` e devolve a sequência de
vértices que formam esse ciclo.

API obrigatória (assinaturas):
```java
public DirectedCycle(Digraph G);
public boolean hasCycle();
public Iterable<Integer> cycle();    // null se acíclico
```

Complexidade-alvo: **O(V + E)**.

### 1.2. `TopologicalSort.java`

Devolve uma ordem topológica do digrafo se ele for um DAG. Deve usar
sua própria `DirectedCycle` para checar e `topsort.DepthFirstOrder.reversePost()`
para obter a ordem.

API:
```java
public TopologicalSort(Digraph G);
public boolean hasOrder();
public Iterable<Integer> order();    // null se há ciclo
public int rank(int v);              // -1 se há ciclo
```

### 1.3. `AcyclicLP.java`

Caminho mais **longo** em um `EdgeWeightedDigraph` acíclico — base do
**Método do Caminho Crítico (CPM)**.

API:
```java
public AcyclicLP(EdgeWeightedDigraph G, int s);
public double distTo(int v);
public boolean hasPathTo(int v);
public Iterable<DirectedEdge> pathTo(int v);
```

Ideia central (você precisa explicar isso no Caderno, com suas palavras):

> Em um DAG, percorrendo os vértices em ordem topológica e
> **relaxando** as arestas saindo de cada vértice processado, ao
> terminar temos para cada `v` o melhor caminho a partir da fonte.
> Para "mais longo" basta inverter o sinal da comparação no relax.

---

## 2. Dataset autoral

Escolha **UMA** das opções abaixo (ou justifique outra equivalente em
complexidade no Caderno). O dataset é **seu**, curado à mão.

### Opção A — Pré-requisitos do seu curso de graduação

- Liste **≥ 25 disciplinas** do seu curso e suas dependências (pré-requisitos).
- Cada aresta `v → w` significa "a disciplina `v` é pré-requisito de `w`".
- Pesos: créditos da disciplina de destino, ou carga horária semanal.

### Opção B — Etapas de um projeto pessoal seu

- Algo real: seu TCC, organização de um evento, mudança de cidade,
  desenvolvimento de um jogo, projeto open-source que você quer começar.
- Cada vértice é uma atividade; arestas mostram dependências;
  pesos são durações estimadas (em dias ou horas).
- Mínimo: **25 atividades**, **40 dependências**.

### Opção C — Pipeline de build de uma ferramenta real

- Pegue um repositório que você acompanha (próprio ou open-source) e
  modele as dependências entre seus testes, módulos ou módulos de build.
- Você precisa documentar como extraiu (manualmente ou via grep).
- Mesmas restrições mínimas.

### Versão **com ciclo** + versão **sem ciclo**

Você entregará **dois arquivos**:

- `data/<usuario>-T1-com-ciclo.txt`: uma versão que contém pelo menos um
  ciclo intencional (você apontou e/ou descobriu);
- `data/<usuario>-T1-sem-ciclo.txt`: a versão saneada, sem ciclo.

A primeira não é "ingênua", é parte do exercício mostrar que sua
`DirectedCycle` aponta o ciclo, e o Caderno relata como você decidiu
quebrá-lo.

**Formato dos arquivos:** padrão Sedgewick.
- Linha 1: `V`
- Linha 2: `E`
- E linhas com `v w` (digrafo simples) ou `v w peso` (ponderado, para
  rodar `AcyclicLP`).

Veja `data/exemplo-curriculo.txt` e `data/exemplo-deps.txt` como referência.

---

## 3. Entregáveis

```
src/tarefas/DirectedCycle.java          # seu código completo
src/tarefas/TopologicalSort.java        # seu código completo
src/tarefas/AcyclicLP.java              # seu código completo
data/<usuario>-T1-com-ciclo.txt         # versão com ciclo
data/<usuario>-T1-sem-ciclo.txt         # versão acíclica e ponderada
tarefas/T1-cadernos/<usuario>.md        # Caderno de Apropriação
```

Substitua `<usuario>` pelo seu username do SIGAA (sem espaços).

---

## 4. Execução esperada

Para testar:

```bash
javac -d classes -sourcepath src $(find src -name "*.java")

# detectar ciclo
java -cp classes tarefas.DirectedCycle data/<usuario>-T1-com-ciclo.txt

# ordem topológica
java -cp classes tarefas.TopologicalSort data/<usuario>-T1-sem-ciclo.txt

# caminho crítico a partir do vértice 0
java -cp classes tarefas.AcyclicLP data/<usuario>-T1-sem-ciclo.txt 0
```

---

## 5. Caderno de Apropriação

Veja `tarefas/caderno-template.md` e `CADERNO-DE-APROPRIACAO.md` para a
estrutura obrigatória. Em especial, esta tarefa exige:

- **Trace manuscrito** da execução do `AcyclicLP` em um subgrafo de até
  6 vértices extraído do seu próprio dataset, mostrando a evolução de
  `distTo[]` e `edgeTo[]` linha por linha.
- **Counterexample** do tipo "por que detectar ciclo apenas olhando
  para vértices com indegree zero (algoritmo de Kahn) ainda funciona,
  MAS a detecção em si NÃO pode ser substituída por 'rode topsort e veja
  se sobram vértices' em todos os contextos, quais?".
- **Reflexão**: em que sua versão saneada (sem ciclo) muda a
  interpretação do problema original? O que você perdeu ao "consertar"
  o grafo?

---

## 6. Regras de processo

- Histórico git da tarefa: **≥ 6 commits**, em **≥ 3 dias diferentes**.
  Mensagens em PT-BR, descritivas (não use `wip`, `fix`, `up`).
- Cada commit deve ter relação clara com um item entregue.
- **Entregas em um único commit serão zeradas automaticamente.**

---

## 7. Sobre uso de IA

Você pode usar IA como apoio. O Caderno foi desenhado para tornar a
delegação total **custosa e detectável**; a expectativa é que você
aprenda fazendo. Leia `CADERNO-DE-APROPRIACAO.md` para entender os
critérios.

Submissões cujo Caderno não tenha dataset autoral, trace manuscrito
real ou counterexample original recebem **zero no Caderno** (50%
da nota), independentemente do código.

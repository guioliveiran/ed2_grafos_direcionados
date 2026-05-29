# Tarefa 2 — Estrutura de redes do mundo real (SCCs)

> **Tema:** curar uma rede direcionada real e responder: *que comunidades
> fechadas existem nessa rede e qual a estrutura entre as comunidades?*

Mini-projeto em duas etapas algorítmicas + Caderno de Apropriação.

| Componente                              | Peso |
|------------------------------------------|------|
| Código de `KosarajuSharirSCC`            | 20%  |
| Código de `SCCCondensation`              | 15%  |
| Dataset autoral em `data/`               | 15%  |
| Caderno de Apropriação                   | 50%  |

> **Esta tarefa depende da T1.** O `SCCCondensation` usa o seu
> `TopologicalSort`. Se você não terminou a T1, termine antes.

---

## 1. Algoritmos a implementar

Em `src/tarefas/`, complete os esqueletos:

### 1.1. `KosarajuSharirSCC.java`

Algoritmo de Kosaraju-Sharir para componentes fortemente conexas (SCCs).
A ideia central é:

1. Calcular a **pós-ordem reversa** do grafo **reverso** (`G.reverse()`).
2. Fazer DFS no grafo **original**, percorrendo os vértices na ordem da
   Fase 1. Cada chamada externa de DFS revela uma SCC inteira.

API:
```java
public KosarajuSharirSCC(Digraph G);
public int count();
public int id(int v);
public boolean stronglyConnected(int v, int w);
```

**Importante:** mantenha o `assert check(G)` no fim do construtor. Ele
usa `exercise.TransitiveClosure` (já pronto) como oráculo lento mas
obviamente correto. Para rodar com a checagem ativa:

```bash
java -ea -cp classes tarefas.KosarajuSharirSCC data/<usuario>-T2.txt
```

Se o assert disparar, a sua implementação de SCC está errada.

### 1.2. `SCCCondensation.java`

O **grafo de condensação** de G é o digrafo C onde:

- cada vértice de C representa uma SCC de G;
- existe uma aresta `(i, j)` em C se há alguma aresta `(v, w)` em G com
  `v ∈ SCC i` e `w ∈ SCC j`, com `i ≠ j` (sem duplicatas).

Por construção, C é um **DAG** — argumente *por quê* no Caderno.

API:
```java
public SCCCondensation(Digraph G);
public int count();
public Digraph condensed();
public int sccOf(int v);
public Iterable<Integer> verticesOf(int sccId);
public Iterable<Integer> topologicalOrderOfSCCs();   // usa sua TopologicalSort
```

---

## 2. Dataset autoral

Escolha **UMA** das opções. Mínimo: **30 vértices, 60 arestas, ao menos
1 SCC com 3+ vértices**.

### Opção A — Rede de seguidores em uma rede social

Pegue uma plataforma onde a relação de "seguir" é direcionada
(Twitter/X, Bluesky, Mastodon, GitHub follows). Selecione 30-60 contas
de uma "vizinhança" (você + pessoas que você segue + algumas a mais que
você quer estudar). Para cada par, registre se A segue B.

Restrição: as contas devem ser **reais e conferíveis**. Você documenta
o método de coleta no Caderno.

### Opção B — Rede de citações entre artigos

Selecione 30-50 artigos acadêmicos reais (Google Scholar, arXiv, DBLP)
em um tema do seu interesse. Aresta `A → B` significa "A cita B".

### Opção C — Rede de imports/dependências em um repositório real

Escolha um repositório (próprio ou open-source pequeno) e extraia as
dependências entre arquivos `.py`/`.js`/`.java`/`.ts`. Aresta `arquivo_A → arquivo_B`
se `arquivo_A` importa `arquivo_B`.

### Mapeamento obrigatório

Os arquivos no formato Sedgewick usam IDs numéricos `0..V-1`. Você
**deve** entregar um arquivo `data/<usuario>-T2-mapeamento.md` no
formato:

```
| ID | Entidade real           | Notas                       |
|----|-------------------------|------------------------------|
| 0  | @alice (Bluesky)        | minha amiga de aula         |
| 1  | @bob_phd                | pesquisador da área X       |
| 2  | @collective_news        | conta de notícias da turma  |
...
```

O mapeamento é parte da auditoria do Caderno; sem ele, sua
interpretação não pode ser verificada.

---

## 3. Entregáveis

```
src/tarefas/KosarajuSharirSCC.java
src/tarefas/SCCCondensation.java
data/<usuario>-T2.txt                       # rede no formato Sedgewick
data/<usuario>-T2-mapeamento.md             # IDs → entidades reais
tarefas/T2-cadernos/<usuario>.md
```

---

## 4. Execução esperada

```bash
javac -d classes -sourcepath src $(find src -name "*.java")

java -ea -cp classes tarefas.KosarajuSharirSCC data/<usuario>-T2.txt
java -cp classes tarefas.SCCCondensation data/<usuario>-T2.txt
```

A primeira execução não pode disparar o assert. A segunda deve mostrar
as SCCs agrupadas, o grafo de condensação e sua ordem topológica.

---

## 5. Caderno de Apropriação

Veja `tarefas/caderno-template.md` e `CADERNO-DE-APROPRIACAO.md`. Em
especial, esta tarefa exige:

- **Trace manuscrito** de um Kosaraju-Sharir manual em um subgrafo de
  até 6 vértices extraído do seu próprio dataset: mostre as DUAS fases
  (pós-ordem reversa no reverso + DFS no original).
- **Counterexample**: construir um digrafo pequeno em que rodar uma
  única DFS (sem usar o grafo reverso) leva a uma resposta errada para
  SCCs. Explicar por quê.
- **Interpretação domínio-específica**: pelo menos UMA SCC do seu
  dataset DEVE ser interpretada no Caderno em termos do mundo real
  (quem são essas contas? por que elas formam uma SCC? isso revela
  algo sobre comportamento, comunidade, dependência circular?).
- **Surpresa**: alguma SCC ou padrão na condensação que você não
  previu ao montar o dataset.

---

## 6. Regras de processo

Idênticas à T1: **≥ 6 commits em ≥ 3 dias**, mensagens em PT-BR.
Entrega single-commit zera a tarefa.

---

## 7. Sobre uso de IA

Mesma regra da T1. O ponto que torna delegação difícil aqui é a
**interpretação do domínio**: a IA não conhece quem você escolheu
seguir, qual área você está estudando, quais arquivos do seu repositório
têm relevância especial. A interpretação tem que ser sua.

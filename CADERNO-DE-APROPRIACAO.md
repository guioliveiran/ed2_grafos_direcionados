# Caderno de Apropriação — Regras e Critérios

Cada tarefa (T1 e T2) exige um **Caderno de Apropriação** entregue em
`tarefas/T<N>-cadernos/<usuario>.md`. O Caderno vale **50% da nota** da
tarefa. Use `tarefas/caderno-template.md` como ponto de partida.

Este documento descreve a estrutura obrigatória e os critérios de
zeramento por seção.

---

## Por que existe esta exigência

Você pode usar IA como apoio. O Caderno foi desenhado para tornar a
delegação total da tarefa **custosa e detectável**.
A expectativa é que você aprenda fazendo: artefatos como dataset
autoral, trace à mão, bug com SHA real e perguntas defensivas existem
para ancorar o seu próprio raciocínio sobre o trabalho.

---

## Estrutura obrigatória (7 seções)

A ausência de **qualquer** seção zera o Caderno (50% da nota).

### § 1. Dataset autoral

Mostre que o dataset é seu, único, e foi montado com decisão consciente:

- **Origem documentada**: URL, processo de extração, ferramenta usada,
  ou foto da fonte se montou à mão.
- **Schema**: o que é vértice, o que é aresta, o que é peso (se houver).
- **Certificado de unicidade**:
  - `V`, `E`, soma de in-degrees, soma de out-degrees
  - **SHA-256** do arquivo de dados:
    ```bash
    shasum -a 256 data/<usuario>-T<N>.txt
    ```
    Cole o hash no Caderno. Datasets idênticos entre alunos são
    detectados.
- **Três observações** que você fez à mão ao montar o dataset
  (ex.: "Reparei que o nó X aparecia muito porque...").

**Critério de zeramento da seção:** reutilizar `tinyDG.txt` /
`tinyDAG.txt` como dataset; dataset abaixo do tamanho mínimo;
ausência de SHA-256 ou observações.

---

### § 2. Modelagem

A escolha de o que é vértice/aresta/peso quase nunca é única. Mostre
que você pensou:

- **Justificativa** da escolha que você fez.
- **Três alternativas** que você considerou e descartou, com a razão de
  cada descarte.
- **Limitações conhecidas** do seu modelo (o que ele NÃO consegue
  representar bem).

**Critério de zeramento:** menos de três alternativas; justificativas
genéricas que não citam particularidades do seu dataset.

---

### § 3. Trace manuscrito (âncora do Caderno)

- **Trace desenhado à mão** executando o algoritmo passo a passo em um
  subgrafo de **≤ 6 vértices** extraído do seu próprio dataset. Pode
  ser em papel (e entregar a foto) ou em [Excalidraw](https://excalidraw.com/)
  (e entregar o PNG exportado).
- Inclua: **assinatura sua + data**, desenhadas à mão (não digitadas).
- Para T1, o trace é do `AcyclicLP` (mostre a evolução de `distTo[]` e
  `edgeTo[]` em cada vértice processado em ordem topológica).
- Para T2, o trace é do `KosarajuSharirSCC` (mostre AS DUAS fases:
  pós-ordem no grafo reverso, depois DFS no original).
- Cole, ao lado da foto, a saída do seu código rodado **sobre o mesmo
  subgrafo** (você prepara um arquivo `data/<usuario>-T<N>-trace.txt`
  com esse subgrafo).
- O resultado do trace tem que bater com a saída do código.

**Como fazer, na prática:**

1. Escolha 4-6 vértices do seu dataset que formem um subgrafo
   conectado e interessante (não pegue vértices isolados).
2. Salve esse recorte em `data/<usuario>-T<N>-trace.txt` no formato
   Sedgewick. Renumere para `0..k-1` se ajudar a clareza.
3. No papel ou no Excalidraw, desenhe o subgrafo (vértices como
   círculos, arestas como setas; para T1 inclua os pesos).
4. Execute o algoritmo à mão, anotando o estado das estruturas
   internas a CADA passo significativo. Não pule passos "óbvios", é
   exatamente neles que a correção verifica se você entendeu.
5. Assine e date (à mão). Salve como foto (papel) ou PNG (Excalidraw).

**Exemplo de trace válido para T1** (`AcyclicLP`, fonte = 0):

```
Subgrafo (4 vértices, 4 arestas):
  0 → 1 (peso 3)
  0 → 2 (peso 5)
  1 → 3 (peso 4)
  2 → 3 (peso 1)

Inicial:  distTo = [0, -∞, -∞, -∞]    edgeTo = [-, -, -, -]
Ordem topológica: 0, 1, 2, 3

Processa 0:
  relaxa 0→1 (peso 3): -∞ < 0+3  →  distTo[1] = 3, edgeTo[1] = 0→1
  relaxa 0→2 (peso 5): -∞ < 0+5  →  distTo[2] = 5, edgeTo[2] = 0→2
  distTo = [0, 3, 5, -∞]

Processa 1:
  relaxa 1→3 (peso 4): -∞ < 3+4  →  distTo[3] = 7, edgeTo[3] = 1→3
  distTo = [0, 3, 5, 7]

Processa 2:
  relaxa 2→3 (peso 1): 7 NÃO < 5+1=6  →  NÃO atualiza
  (queremos o caminho MAIS LONGO; o caminho via 1 dá 7, que é maior)

Processa 3: nada a relaxar.

Resultado: caminho mais longo de 0 a 3 = 7, via 0→1→3.
```

**Exemplo de trace válido para T2** (`KosarajuSharirSCC`):

```
Subgrafo (4 vértices, 4 arestas):
  0 → 1
  1 → 2
  2 → 0     ← forma um ciclo
  1 → 3

Fase 1 — DFS no grafo REVERSO, coletando pós-ordem reversa

  Grafo reverso:  1→0,  2→1,  0→2,  3→1

  DFS a partir de 0:
    visito 0 → 2 → 1   (e adj_rev(1) só tem 0, já marcado)
    pós-ordem desta árvore: 1, 2, 0
  DFS a partir de 3 (ainda não visitado):
    visito 3
    pós-ordem: 3

  Pós-ordem total:    [1, 2, 0, 3]
  Pós-ordem REVERSA:  [3, 0, 2, 1]   ← usada na Fase 2

Fase 2 — DFS no grafo ORIGINAL, percorrendo na ordem da Fase 1

  Visito 3 (não marcado):
    adj(3) = ∅
    SCC encontrada: {3}                          count = 1
  Visito 0 (não marcado):
    DFS atinge 0 → 1 → 2  (e 2→0 já está marcado, então a DFS para)
    SCC encontrada: {0, 1, 2}                    count = 2
  Visito 2, 1: já marcados, pulo.

Resultado: 2 SCCs — {3} e {0, 1, 2}.
```

> Seu trace pode estar em formato manuscrito mais solto (anotações na
> margem, setinhas, tabelas), mas precisa mostrar o **mesmo nível de
> detalhe** dos exemplos acima.

**Critério de zeramento:** ausência de trace; trace sem assinatura/data
desenhadas à mão; trace cujo resultado NÃO bate com a saída do código.

---

### § 4. Erros vividos

Relate **um bug** que você realmente cometeu durante a tarefa, com:

- **(a) Sintoma observado** — qual foi a saída concreta que te alertou?
- **(b) Hipótese inicial errada** — o que você achou que era?
- **(c) Momento da descoberta** — como você percebeu a causa real?
- **(d) SHA do commit** que corrigiu o bug:
  ```bash
  git log --oneline --all | grep <palavra-chave-da-mensagem>
  ```

**Critério de zeramento:** ausência da seção; bug genérico tipo "tinha
um typo"; commit referenciado que não existe no histórico git.

---

### § 5. Resultados específicos sobre o próprio dataset

- Saídas do programa rodando sobre `data/<usuario>-T<N>.txt`. Cole o
  output bruto.
- Pelo menos **3 verificações cruzadas** no formato:
  *"Minha implementação reporta X. Eu verifico manualmente que isso faz
  sentido porque Y, no meu dataset."*
- Pelo menos **uma surpresa**: algo que o algoritmo revelou que você
  não tinha previsto ao montar o dataset.

**Critério de zeramento:** ausência de verificações cruzadas concretas;
"surpresa" genérica.

---

### § 6. Counterexample original

Construa **um input de ≤ 6 vértices** onde uma alternativa "ingênua" à
sua solução falharia, e explique a falha em 2-4 frases.

Para T1, sugestões (não exclusivas):
- Por que ordenar topologicamente por *indegree zero* iterativamente
  (algoritmo de Kahn) com uma quebra prematura pode dar resposta
  incorreta?
- Por que não basta detectar "vértice com aresta para si mesmo" para
  encontrar ciclo?

Para T2, sugestões:
- Por que rodar DFS apenas no grafo original (sem usar o reverso) leva
  a uma resposta errada para SCCs?
- Por que dois vértices podem ser mutuamente alcançáveis sem estarem
  na mesma SCC se você só olha alcançabilidade transitiva sem
  identificar componentes?

Entregue também o arquivo `data/<usuario>-T<N>-counterexample.txt` no
formato Sedgewick para que seu counterexample seja **executável**.

**Critério de zeramento:** counterexample idêntico ao do livro Sedgewick
ou a exemplos genéricos da internet; explicação que não usa o input que
você construiu; arquivo `.txt` correspondente ausente.

---

### § 7. Defesa por escrito

Imagine que um colega de classe quer "verificar que você entendeu de
verdade". Escreva **5 perguntas** que ele/ela poderia fazer **especificamente
sobre o seu dataset e a sua implementação**, e responda cada uma em
2-4 frases.

Perguntas triviais ("o que é DFS?") zeram esta seção. Espera-se algo
como:

> *"No seu dataset, por que o vértice 17 aparece no caminho crítico
> mesmo tendo um peso baixo?"*
>
> R: *Porque ele está no ÚNICO trecho que conecta a SCC dos pré-requisitos
> de cálculo com a SCC dos pré-requisitos de programação. Se eu tiro o 17,
> os 30 dias da etapa de simulação não conseguem começar. Confirmei
> isso rodando o `AcyclicLP` sem a aresta saindo dele e o `distTo` do
> destino caiu de 219 para 187.*

**Critério de zeramento:** perguntas genéricas; respostas que não
referenciam particularidades do dataset/implementação.

---

## Mecanismos de processo

### Histórico git verificável

- **≥ 6 commits** para cada tarefa.
- **≥ 3 dias diferentes** entre o primeiro e o último commit da tarefa.
- Mensagens em PT-BR, de pelo menos uma frase descritiva. `wip`,
  `fix`, `up`, `commit` (literalmente "commit") **são rejeitados**.
- Cada commit deve ter relação com um entregável.

Comando usado para auditar:
```bash
git log --shortstat --since=<data-início-da-tarefa> -- src/tarefas/ data/ tarefas/T<N>-cadernos/
```

**Entrega em commit único = zero na tarefa inteira.**

### Coerência entre artefatos

Antes de entregar, confira que:

- O hash SHA-256 no §1 bate com o arquivo `data/<usuario>-T<N>.txt`
  que você submeteu.
- O trace manuscrito do §3 bate com a saída do código rodado sobre o
  mesmo subgrafo.
- O counterexample do §6 está no `data/<usuario>-T<N>-counterexample.txt`
  e é executável.

Inconsistências entre artefatos são tratadas como zeramento da seção
afetada.

---

## O que não conta como Caderno

- Repetir o enunciado da tarefa.
- Explicações genéricas que não usam particularidades do seu trabalho.
- Texto que parece ter sido 100% gerado por IA: parágrafos longos com
  estrutura simétrica, generalidades sem citar nomes/IDs do seu
  dataset, ausência de marcas pessoais (você, seu projeto, sua dúvida).

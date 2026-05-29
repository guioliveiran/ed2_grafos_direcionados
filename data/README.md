# Pasta `data/`

Esta pasta contém:

1. **Exemplos didáticos pequenos** (`exemplo-*.txt`) que você usa para
   testar sua implementação antes de aplicar sobre seu dataset autoral.
2. **Seus próprios datasets** entregues como `<usuario>-T<N>.txt` (e
   variantes: mapeamento, counterexample, trace).

## Formato dos arquivos

Padrão Sedgewick. Há duas variantes, dependendo do uso.

### Digrafo simples (sem pesos)

```
<V>                  ← número de vértices
<E>                  ← número de arestas
<v> <w>              ← E linhas de pares
<v> <w>
...
```

Vértices são inteiros `0..V-1`. Cada linha de aresta `v w` representa a
aresta direcionada `v → w`. Espaços extras e linhas em branco são tolerados
pelo leitor `In`.

Exemplo: `tinyDG.txt`, `tinyDAG.txt`, `data/exemplo-curriculo.txt`.

### Digrafo ponderado

```
<V>
<E>
<v> <w> <peso>
<v> <w> <peso>
...
```

Pesos são `double`. Para `AcyclicLP`, espera-se pesos positivos.

Exemplo: `data/exemplo-deps.txt`.

## Tamanhos mínimos para os datasets autorais

- **T1:** V ≥ 25, E ≥ 40. Entregar duas versões (com e sem ciclo).
- **T2:** V ≥ 30, E ≥ 60. Ao menos uma SCC com ≥ 3 vértices.

## Convenção de nomes

- `<usuario>-T<N>.txt` — dataset principal.
- `<usuario>-T<N>-mapeamento.md` — IDs → entidades reais (T2).
- `<usuario>-T<N>-counterexample.txt` — input do counterexample do Caderno.
- `<usuario>-T<N>-trace.txt` — subgrafo (≤ 6 vértices) usado no trace manuscrito.
- `<usuario>-T1-com-ciclo.txt` / `<usuario>-T1-sem-ciclo.txt` — duas versões da T1.

Substitua `<usuario>` pelo seu username (sem espaços; ex.: `joao.silva`).

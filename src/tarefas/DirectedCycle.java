package tarefas;

import java.io.File;
import base.*;

/**
 * TAREFA 1 — Detecção de ciclos em um digrafo.
 *
 * Você deve implementar uma classe que, dado um {@code Digraph},
 * descubra se existe um ciclo direcionado e, em caso afirmativo,
 * devolva a sequência de vértices que formam um ciclo encontrado.
 *
 * Requisitos da API (não alterar as assinaturas):
 * - {@code hasCycle()} → true se existe pelo menos um ciclo
 * - {@code cycle()}    → sequência de vértices do ciclo (ou null se acíclico)
 *
 * Restrições:
 * - NÃO use Map/Set/List da biblioteca padrão. Use as estruturas
 * em {@code base/} ({@code Stack}, {@code Bag}) e {@code breadth/Queue}.
 * - Complexidade-alvo: O(V + E). Justifique no Caderno por que sua
 * implementação atinge essa complexidade citando linhas do seu código.
 *
 * Dicas:
 * - DFS com três estados por vértice: "não visitado", "na pilha atual"
 * e "já terminou". Detectar aresta v → w onde w está "na pilha atual"
 * é o que caracteriza ciclo.
 * - Para reconstruir os vértices do ciclo, mantenha um array {@code edgeTo}
 * análogo ao usado em BFS para reconstrução de caminhos.
 *
 * Leitura recomendada: Sedgewick & Wayne, Algorithms 4ed, Seção 4.2,
 * "Cycles and DAGs".
 */
public class DirectedCycle {

    private boolean[] marked;
    private int[] edgeTo;
    private boolean[] onStack;
    private Stack<Integer> cycle;

    public DirectedCycle(Digraph G) {
        int V = G.V();
        this.marked = new boolean[V];
        this.edgeTo = new int[V];
        this.onStack = new boolean[V];
        this.cycle = null;

        for (int v = 0; v < V; v++) {
            if (!marked[v] && !hasCycle()) {
                dfs(G, v);
            }
        }
    }

    private void dfs(Digraph G, int v) {
        marked[v] = true;
        onStack[v] = true;

        for (int w : G.adj(v)) {
            if (hasCycle()) {
                return;
            } else if (!marked[w]) {
                edgeTo[w] = v;
                dfs(G, w);
            } else if (onStack[w]) {
                cycle = new Stack<>();
                for (int x = v; x != w; x = edgeTo[x]) {
                    cycle.push(x);
                }
                cycle.push(w);
                cycle.push(v);
            }
        }

        onStack[v] = false;
    }

    public boolean hasCycle() {
        return cycle != null;
    }

    public Iterable<Integer> cycle() {
        return cycle;
    }

    public static void main(String[] args) {
        String filename = args.length > 0 ? args[0] : "tinyDG.txt";
        In in = new In(new File(filename));
        Digraph G = new Digraph(in);
        DirectedCycle finder = new DirectedCycle(G);

        if (finder.hasCycle()) {
            System.out.print("Ciclo encontrado: ");
            for (int v : finder.cycle()) System.out.print(v + " ");
            System.out.println();
        } else {
            System.out.println("Grafo é acíclico (DAG).");
        }
    }
}
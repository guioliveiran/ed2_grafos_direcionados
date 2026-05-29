package tarefas;

import java.io.File;
import base.*;
import topsort.DepthFirstOrder;

/**
 * TAREFA 1 — Ordenação topológica de um digrafo acíclico.
 *
 * Faz sentido apenas em DAGs. Se o grafo tem ciclo, sua classe
 * deve sinalizar isso via {@code hasOrder() == false}.
 *
 * Requisitos da API:
 * - {@code hasOrder()} → true se o grafo é acíclico e admite ordem topológica
 * - {@code order()}    → ordem dos vértices (ou null se houver ciclo)
 * - {@code rank(int v)} → posição (0-indexada) de v na ordem (ou -1)
 *
 * Você DEVE reutilizar:
 * - {@code DirectedCycle} (sua implementação) para checar aciclicidade;
 * - {@code topsort.DepthFirstOrder.reversePost()} para obter a ordem
 * a partir do DFS.
 *
 * Por que reverso da pós-ordem produz ordem topológica? Você precisa
 * argumentar isso no Caderno em § Reflexão. Não basta dizer "é o que
 * o livro faz".
 *
 * Complexidade-alvo: O(V + E).
 */
public class TopologicalSort {

    private Iterable<Integer> order;
    private int[] rank;

    public TopologicalSort(Digraph G) {
        DirectedCycle cycleFinder = new DirectedCycle(G);

        if (!cycleFinder.hasCycle()) {
            DepthFirstOrder dfo = new DepthFirstOrder(G);
            this.order = dfo.reversePost();

            this.rank = new int[G.V()];
            for (int v = 0; v < G.V(); v++) {
                this.rank[v] = -1;
            }

            int i = 0;
            for (int v : order) {
                this.rank[v] = i++;
            }
        } else {
            this.order = null;
            this.rank = null;
        }
    }

    public Iterable<Integer> order() {
        return order;
    }

    public boolean hasOrder() {
        return order != null;
    }

    public int rank(int v) {
        if (!hasOrder() || v < 0 || v >= rank.length) {
            return -1;
        }
        return rank[v];
    }

    public static void main(String[] args) {
        String filename = args.length > 0 ? args[0] : "tinyDAG.txt";
        In in = new In(new File(filename));
        Digraph G = new Digraph(in);
        TopologicalSort topo = new TopologicalSort(G);

        if (topo.hasOrder()) {
            System.out.println("Ordem topológica:");
            for (int v : topo.order()) System.out.println("  " + v);
        } else {
            System.out.println("Grafo tem ciclo — não admite ordem topológica.");
        }
    }
}
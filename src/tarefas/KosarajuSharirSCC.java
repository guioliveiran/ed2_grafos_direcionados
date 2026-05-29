package tarefas;

import java.io.File;
import base.*;
import topsort.DepthFirstOrder;
import breadth.Queue;
import exercise.TransitiveClosure;

/**
 * TAREFA 2 — Componentes fortemente conexas via Kosaraju-Sharir.
 *
 * Duas vértices v e w pertencem à mesma SCC se existe caminho
 * direcionado de v até w E de w até v.
 *
 * Estratégia (você precisa argumentar POR QUE funciona, no Caderno):
 * FASE 1 — calcule a pós-ordem reversa do grafo REVERSO (G.reverse()).
 * FASE 2 — execute DFS no grafo ORIGINAL, percorrendo os vértices
 * externamente na ordem da Fase 1. Cada chamada externa de
 * DFS revela uma SCC.
 *
 * Requisitos da API:
 * - {@code count()}             → número de SCCs
 * - {@code id(int v)}           → identificador da SCC de v
 * - {@code stronglyConnected(v, w)} → true se v e w estão na mesma SCC
 *
 * Você DEVE manter o {@code assert check(G)} no fim do construtor — ele
 * usa {@code exercise.TransitiveClosure} como oráculo (algoritmo lento
 * mas obviamente correto) para validar sua resposta. Para rodar com a
 * checagem activa, use {@code java -ea}.
 *
 * Complexidade-alvo: O(V + E).
 */
public class KosarajuSharirSCC {

    private boolean[] marked;
    private int[] id;
    private int count;

    public KosarajuSharirSCC(Digraph G) {
        int V = G.V();
        this.marked = new boolean[V];
        this.id = new int[V];
        this.count = 0;

        DepthFirstOrder dfs = new DepthFirstOrder(G.reverse());

        for (int v : dfs.reversePost()) {
            if (!marked[v]) {
                dfs(G, v);
                count++;
            }
        }

        assert check(G);
    }

    private void dfs(Digraph G, int v) {
        marked[v] = true;
        id[v] = count;
        for (int w : G.adj(v)) {
            if (!marked[w]) {
                dfs(G, w);
            }
        }
    }

    public int count() {
        return count;
    }

    public boolean stronglyConnected(int v, int w) {
        return id[v] == id[w];
    }

    public int id(int v) {
        return id[v];
    }

    // Mantenha esta verificação. Ela usa TransitiveClosure (já pronto em
    // src/exercise/) para confirmar que sua resposta está correta.
    @SuppressWarnings("unused")
    private boolean check(Digraph G) {
        TransitiveClosure tc = new TransitiveClosure(G);
        for (int v = 0; v < G.V(); v++) {
            for (int w = 0; w < G.V(); w++) {
                if (stronglyConnected(v, w) != (tc.reachable(v, w) && tc.reachable(w, v)))
                    return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String filename = args.length > 0 ? args[0] : "tinyDG.txt";
        In in = new In(new File(filename));
        Digraph G = new Digraph(in);
        KosarajuSharirSCC scc = new KosarajuSharirSCC(G);

        int m = scc.count();
        System.out.println(m + " componentes fortemente conexas");

        Queue<Integer>[] components = (Queue<Integer>[]) new Queue[m];
        for (int i = 0; i < m; i++) components[i] = new Queue<Integer>();
        for (int v = 0; v < G.V(); v++) components[scc.id(v)].enqueue(v);

        for (int i = 0; i < m; i++) {
            for (int v : components[i]) System.out.print(v + " ");
            System.out.println();
        }
    }
}
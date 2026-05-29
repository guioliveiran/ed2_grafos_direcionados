package tarefas;

import java.io.File;
import base.*;
import topsort.DepthFirstOrder;
import topsort.DirectedEdge;
import topsort.EdgeWeightedDigraph;

/**
 * TAREFA 1 — Caminho mais LONGO em DAG ponderado (CPM).
 *
 * Dado um {@code EdgeWeightedDigraph} acíclico e um vértice fonte s,
 * encontre, para cada vértice v, o caminho de s até v de MAIOR peso.
 *
 * Aplicação: caminho crítico em planejamento de projetos.
 * - Vértices = atividades.
 * - Arestas = dependências; peso = duração.
 * - {@code distTo(v)} = tempo mínimo para concluir v assumindo que
 * todas as dependências precisam estar prontas.
 *
 * Requisitos da API:
 * - {@code distTo(int v)}    → maior peso de caminho s → v
 * - {@code hasPathTo(int v)} → true se v é alcançável a partir de s
 * - {@code pathTo(int v)}    → arestas que formam o caminho (ou null)
 *
 * Restrições e dicas:
 * - Não use Dijkstra (não foi visto em aula e seria errado neste caso —
 * pesos negativos quebrariam, mas o algoritmo certo é mais simples).
 * - A ideia: percorra os vértices em ORDEM TOPOLÓGICA. Para cada vértice
 * v processado, relaxe todas as arestas saindo de v.
 * - "Relaxar" para caminho mais longo: se {@code distTo[w] < distTo[v] + e.weight()},
 * atualize.
 * - Use {@code DepthFirstOrder.reversePost()} para obter a ordem topológica.
 *
 * Complexidade-alvo: O(V + E).
 */
public class AcyclicLP {

    private final double[] distTo;
    private final DirectedEdge[] edgeTo;

    public AcyclicLP(EdgeWeightedDigraph G, int s) {
        int V = G.V();
        this.distTo = new double[V];
        this.edgeTo = new DirectedEdge[V];

        for (int v = 0; v < V; v++) {
            distTo[v] = Double.NEGATIVE_INFINITY;
        }
        distTo[s] = 0.0;

        DepthFirstOrder dfo = new DepthFirstOrder(G);
        Iterable<Integer> order = dfo.reversePost();

        for (int v : order) {
            if (distTo[v] != Double.NEGATIVE_INFINITY) {
                for (DirectedEdge e : G.adj(v)) {
                    relax(e);
                }
            }
        }
    }

    private void relax(DirectedEdge e) {
        int v = e.from();
        int w = e.to();
        if (distTo[w] < distTo[v] + e.weight()) {
            distTo[w] = distTo[v] + e.weight();
            edgeTo[w] = e;
        }
    }

    public double distTo(int v) {
        return distTo[v];
    }

    public boolean hasPathTo(int v) {
        return distTo[v] > Double.NEGATIVE_INFINITY;
    }

    public Iterable<DirectedEdge> pathTo(int v) {
        if (!hasPathTo(v)) return null;

        Stack<DirectedEdge> path = new Stack<>();
        for (DirectedEdge e = edgeTo[v]; e != null; e = edgeTo[e.from()]) {
            path.push(e);
        }
        return path;
    }

    public static void main(String[] args) {
        String filename = args.length > 0 ? args[0] : "data/exemplo-deps.txt";
        int s = args.length > 1 ? Integer.parseInt(args[1]) : 0;

        In in = new In(new File(filename));
        EdgeWeightedDigraph G = new EdgeWeightedDigraph(in);
        AcyclicLP lp = new AcyclicLP(G, s);

        for (int v = 0; v < G.V(); v++) {
            if (lp.hasPathTo(v)) {
                System.out.printf("%d → %d (peso = %.2f): ", s, v, lp.distTo(v));
                for (DirectedEdge e : lp.pathTo(v)) System.out.print(e + "  ");
                System.out.println();
            } else {
                System.out.printf("%d → %d        sem caminho%n", s, v);
            }
        }
    }
}
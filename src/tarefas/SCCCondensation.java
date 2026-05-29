package tarefas;

import java.io.File;
import base.*;

/**
 * TAREFA 2 — Grafo de condensação a partir das SCCs.
 *
 * A condensação de um digrafo G é o digrafo C onde:
 * - cada vértice de C representa uma SCC de G;
 * - existe uma aresta (i, j) em C se existe alguma aresta (v, w) em G
 * com v ∈ SCC i e w ∈ SCC j, com i ≠ j (sem arestas paralelas).
 *
 * Por construção, C é um DAG. Você deve justificar isso no Caderno
 * em § Reflexão (uma frase basta, mas argumentada).
 *
 * Requisitos da API:
 * - {@code count()}                       → número de SCCs (= |V| de C)
 * - {@code condensed()}                   → o digrafo de condensação
 * - {@code sccOf(int v)}                  → id da SCC à qual v pertence
 * - {@code verticesOf(int sccId)}         → vértices de G que estão em sccId
 * - {@code topologicalOrderOfSCCs()}      → SCCs em ordem topológica
 *
 * Você DEVE reutilizar:
 * - {@code KosarajuSharirSCC} (sua, da Tarefa 2);
 * - {@code TopologicalSort} (sua, da Tarefa 1) para ordenar a condensação.
 *
 * Cuidados:
 * - Não duplique arestas no grafo condensado. Use uma estrutura
 * auxiliar (Set/boolean[][]) para evitar pares (i, j) repetidos.
 * - Use as estruturas de {@code base/} e {@code breadth/} para listas.
 * Set/Map da biblioteca padrão são aceitos APENAS aqui (não nas
 * outras tarefas) e somente para deduplicar pares.
 *
 * Complexidade-alvo: O(V + E).
 */
public class SCCCondensation {

    private KosarajuSharirSCC scc;
    private Digraph condensationGraph;
    private Bag<Integer>[] sccVertices;

    @SuppressWarnings("unchecked")
    public SCCCondensation(Digraph G) {
        this.scc = new KosarajuSharirSCC(G);
        int sccCount = scc.count();

        this.sccVertices = (Bag<Integer>[]) new Bag[sccCount];
        for (int i = 0; i < sccCount; i++) {
            sccVertices[i] = new Bag<Integer>();
        }

        for (int v = 0; v < G.V(); v++) {
            sccVertices[scc.id(v)].add(v);
        }

        this.condensationGraph = new Digraph(sccCount);
        boolean[][] addedEdge = new boolean[sccCount][sccCount];

        for (int v = 0; v < G.V(); v++) {
            int sccV = scc.id(v);
            for (int w : G.adj(v)) {
                int sccW = scc.id(w);
                if (sccV != sccW && !addedEdge[sccV][sccW]) {
                    condensationGraph.addEdge(sccV, sccW);
                    addedEdge[sccV][sccW] = true;
                }
            }
        }
    }

    public int count() {
        return scc.count();
    }

    public Digraph condensed() {
        return condensationGraph;
    }

    public int sccOf(int v) {
        return scc.id(v);
    }

    public Iterable<Integer> verticesOf(int sccId) {
        return sccVertices[sccId];
    }

    public Iterable<Integer> topologicalOrderOfSCCs() {
        TopologicalSort ts = new TopologicalSort(condensationGraph);
        return ts.order();
    }

    public static void main(String[] args) {
        String filename = args.length > 0 ? args[0] : "tinyDG.txt";
        In in = new In(new File(filename));
        Digraph G = new Digraph(in);
        SCCCondensation cond = new SCCCondensation(G);

        System.out.println(cond.count() + " SCCs.");
        System.out.println("Vértices por SCC:");
        for (int i = 0; i < cond.count(); i++) {
            System.out.print("  SCC " + i + ":");
            for (int v : cond.verticesOf(i)) System.out.print(" " + v);
            System.out.println();
        }

        System.out.println("Grafo de condensação:");
        System.out.println(cond.condensed());

        System.out.print("Ordem topológica das SCCs: ");
        for (int i : cond.topologicalOrderOfSCCs()) System.out.print(i + " ");
        System.out.println();
    }
}
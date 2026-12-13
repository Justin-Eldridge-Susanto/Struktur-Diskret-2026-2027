package Structures;

import java.util.ArrayList;
import java.util.List;

/*
 * implementasi dari Graph dan ada fungsi tambahan untuk yang dibutuhkan dari sebuah flow graph dan dinic
diambil dari https://www.geeksforgeeks.org/dsa/dinics-algorithm-maximum-flow/
 */
public class FlowGraph implements Graph {
    //constants nnt atur aja sesuai ketentuan soal
    public static final int MAX_NODES = 1000000;//ini soalnya kyknya reasonable? blm cek untuk nilai yg lbh gede dr dan rada takut mkn lama sih, meskipun perkiraan 100-1000 jg msh aman

    //attributes
    //NOTE: implementasi adjacency list dengan Map lebih ribet kyknya nnt tipe datanya hrs Map<int, Map<int, int>> dan mikirinya udh pusing
    //NOTE: disini ngga butuh array prev yg nunjuk ke asal sebah edge soalnya ngga dipake aja
    //isi dari setiap array ini adalah data index node atau id sebuah edge
    //setiap edge yang ditambah memiliki id 0-MAX_EDGES
    //nvm ternyata tinggal ngambil dr gfg bruh:'
    private List<Edge>[] adj;
    private int nodes;
    private int edges;

    //constructor
    public FlowGraph(){
        this.adj = new List[MAX_NODES];
        this.nodes = 0;
        this.edges = 0;
    }

    //capabilities
    /** add node biasa, mengembalikan id node yang dibuat 
     * 
     * @see Structures.Graph#addNode()
     */
    @Override
    public int addNode() {
        adj[nodes] = new ArrayList<>();
        this.nodes++;
        return this.nodes-1;
    }

    /** menambahkan sebuah edge dan reverse edgenya (untuk dicic) reference ke edge awal yang dibuat
     * 
     * @see Structures.Graph#addEdge(int, int, int)
     */
    @Override
    public Edge addEdge(int u, int v, int capacity) {
        // normal edge
        Edge a = new Edge(v, 0, capacity, adj[v].size());

        // reverse edge, logikanya sama seperti di atas, hanya from dan to dibalik
        Edge b = new Edge(u, 0, 0, adj[u].size());

        adj[u].add(a);
        adj[v].add(b);
        this.edges+=2;
        return a;
    }
    //getter biasa
    @Override 
    public int nodeCount() { 
        return this.nodes; 
    }
    @Override public int edgeCount() { 
        return this.edges; 
    }
    @Override
    public List<Edge> edgesFrom(int u){
        return adj[u];
    }

    /** push sejumlah flow sebuah edgemow bahwa reverse flownya akan terkurang flownya
     * 
     * @param edge id edge yang akan dipush
     * @param amount jumlah flow yang akan dikirim
     */
    @Override
    public void push(Edge e, int amount) {
        e.flow += amount;
        adj[e.v].get(e.rev).flow -= amount;
    }
}
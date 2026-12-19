package Structures;

import java.util.ArrayList;
import java.util.List;
/*
 * implementasi dari Graph dan ada fungsi tambahan untuk yang dibutuhkan dari sebuah flow graph dan dinic
diambil dari https://www.geeksforgeeks.org/dsa/dinics-algorithm-maximum-flow/
 */
public class FlowGraph implements Graph {
    //constants nnt atur aja sesuai ketentuan soal
    public static final int MAX_NODES = 10_000_000;//ini soalnya kyknya reasonable? blm cek untuk nilai yg lbh gede dr dan rada takut mkn lama sih, meskipun perkiraan 100-1000 jg msh aman

    //attributes
    //NOTE: implementasi adjacency list dengan Map lebih ribet kyknya nnt tipe datanya hrs Map<int, Map<int, int>> dan mikirinya udh pusing
    //NOTE: disini ngga butuh array prev yg nunjuk ke asal sebah edge soalnya ngga dipake aja
    //isi dari setiap array ini adalah data index node atau id sebuah edge
    //setiap edge yang ditambah memiliki id 0-MAX_EDGES
    private List<List<Edge>> adj;
    private int nodes;
    private int edges;

    //constructor
    public FlowGraph(){
        this.adj = new ArrayList<>();
        this.nodes = 0;
        this.edges = 0;
    }

    //capabilities
    /** add node biasa, mengembalikan id node yang dibuat 
     * 
     * @see Structures.Graph#addNode()
     */
    @Override
    public int addNode() throws IndexOutOfBoundsException{
        if(adj.size() == MAX_NODES)throw new IndexOutOfBoundsException("Not enough heap memory");
        adj.add(new ArrayList<>());
        this.nodes++;
        return adj.size()-1;
    }

    /** menambahkan sebuah edge dan reverse edgenya (untuk dicic) reference ke edge awal yang dibuat
     * 
     * @see Structures.Graph#addEdge(int, int, int)
     */
    @Override
    public Edge addEdge(int u, int v, int capacity) {
        // normal edge
        Edge a = new Edge(v, 0, capacity, adj.get(v).size());

        // reverse edge, logikanya sama seperti di atas, hanya from dan to dibalik
        Edge b = new Edge(u, 0, 0, adj.get(u).size());

        // List<Edge> modified_a = adj.get(u);
        // modified_a.add(a);
        // adj.set(u,modified_a);
        adj.get(u).add(a);
        // List<Edge> modified_b = adj.get(v);
        // modified_b.add(b);
        // adj.set(v,modified_b);
        adj.get(v).add(b);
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
        return adj.get(u);
    }

    /** push sejumlah flow sebuah edgemow bahwa reverse flownya akan terkurang flownya
     * 
     * @param edge id edge yang akan dipush
     * @param amount jumlah flow yang akan dikirim
     */
    @Override
    public void push(Edge e, int amount) {
        e.flow += amount;
        adj.get(e.v).get(e.rev).flow -= amount;
    }
}
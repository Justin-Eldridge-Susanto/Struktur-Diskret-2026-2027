package Structures;

//implementasi edge pada sebuah flowgraph, diambil dari gfg:https://www.geeksforgeeks.org/dsa/dinics-algorithm-maximum-flow/

public class Edge {
    public final int v;//terminal node
    public int flow;//flow sekarang
    public final int C;//kapasitas edge
    public final int rev;//id edge reversenya, untuk pencarian cepat

    //constructor
    public Edge(int v, int flow, int C, int rev) {
        this.v = v;
        this.flow = flow;
        this.C = C;
        this.rev = rev;
    }
}

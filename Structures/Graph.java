package Structures;

//java imports
import java.util.List;

/*
 * taken from gfg: https://www.geeksforgeeks.org/dsa/dinics-algorithm-maximum-flow/
 * Representasi sebuah graf (abstract, technically interface disini), tp hanya digunakan untuk FlowGraph.java
 * Asumsinya graph sederhana, (no loops/double edges)
 * bkl lebih enak sih kl ini dihapus, msh ttp jalan jg tp butuh "good" oop design :)
 */ 
public interface Graph {
    int addNode() throws  Exception;
    Edge addEdge(int u, int v, int capacity) ;
    int nodeCount();
    int edgeCount();
    List<Edge> edgesFrom(int u);
    //yg dibawah ini buat implementasi flowgraphnya, harusnya jangan dimasukin kesini tp butuhnya buat engine nnt
    void push(Edge e, int amount);
}
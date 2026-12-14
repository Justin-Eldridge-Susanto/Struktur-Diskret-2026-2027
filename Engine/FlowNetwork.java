package Engine;

import Structures.Edge;
import Structures.RouteEdge;
import Structures.Graph;
import java.util.List;
//output dari class NetworkBuilder, digunakan untuk dinic dan solver
public class FlowNetwork {


    public final Graph graph; //graf awal
    public final int source;  //jumlah source
    public final int sink;    //jumlah node terminal
    public final long totalPeople; //total orang
    public final List<RouteEdge> routeEdges; //sisi yang digunakan

    //constructor
    public FlowNetwork(Graph graph, int source, int sink, long totalPeople, List<RouteEdge> routeEdges) {
        this.graph = graph;
        this.source = source;
        this.sink = sink;
        this.totalPeople = totalPeople;
        this.routeEdges = routeEdges;
    }
}

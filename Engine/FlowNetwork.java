package Engine;

import Structures.Edge;
import Structures.Graph;
import java.util.List;
//output dari class NetworkBuilder, digunakan untuk dinic dan solver
public class FlowNetwork {

    //inner class untuk pembantu pencatatan hasil optimal
    public static class RouteEdge {
        public final Edge edge;
        public final int from, to, departTime, duration;

        public RouteEdge(Edge edge, int from, int to, int departTime, int duration) {
            this.edge = edge;
            this.from = from;
            this.to = to;
            this.departTime = departTime;
            this.duration = duration;
        }
    }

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

package Structures;

//kelas untuk mengakomodasi edge dengan waktukepergian dan durasi
public class RouteEdge {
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

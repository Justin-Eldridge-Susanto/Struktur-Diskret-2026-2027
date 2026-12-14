package Engine;

import Structures.RouteEdge;
import java.util.ArrayList;
import java.util.List;

//bisection dan iterasi
public class EvacuationSolver {
    private final NetworkBuilder builder;

    public EvacuationSolver(NetworkBuilder builder) {
        this.builder = builder;
    }

    // cek apakah semua orang bisa dievakuasi dalam waktu k
    private boolean feasible(int k) {
        FlowNetwork net = builder.timeLimit(k).build();
        int flow = new Dinic(net.graph).maxFlow(net.source, net.sink);
        return flow >= net.totalPeople;
    }

    public EvacuationResult solve() {
        if (feasible(0)) return reconstruct(0);

        // cari R yang memungkinkan 
        int R = 1;
        boolean ok = feasible(R);
        while (!ok) {
            R *= 2;
            ok = feasible(R);
        }
        // bisection
        int L = (R == 1) ? 0 : R / 2;
        while (R - L > 1) {
            int mid = L + (R - L) / 2;
            if (feasible(mid)) R = mid; else L = mid;
        }
        return reconstruct(R);
    }

    //pemangunan lagi graf time expanded dengan time likit k, dan penjalanan dinic
    private EvacuationResult reconstruct(int best) {
        FlowNetwork net = builder.timeLimit(best).build();
        new Dinic(net.graph).maxFlow(net.source, net.sink);

        List<EvacuationResult.RouteUse> uses = new ArrayList<>();
        for (RouteEdge re : net.routeEdges) {
            int f = re.edge.flow;   // kapasitas awal - residual
            if (f > 0) uses.add(new EvacuationResult.RouteUse(re.departTime, re.from, re.to, re.duration, f));
        }
        uses.sort((x, y) -> x.time != y.time ? Integer.compare(x.time, y.time) : Integer.compare(x.from, y.from));
        return new EvacuationResult(best, uses);
    }
}
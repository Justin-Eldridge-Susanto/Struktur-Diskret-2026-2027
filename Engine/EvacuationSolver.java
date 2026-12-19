package Engine;

import Structures.RouteEdge;
import java.util.ArrayList;
import java.util.List;

//bisection dan iterasi
public class EvacuationSolver {
    //untuk build flownetworknya
    private final NetworkBuilder builder;

    //constructor
    public EvacuationSolver(NetworkBuilder builder) {
        this.builder = builder;
    }

    // cek apakah semua orang bisa dievakuasi dalam waktu k
    private boolean feasible(int k) throws IndexOutOfBoundsException{
        FlowNetwork net = builder.timeLimit(k).build();//buat flownetworknya
        int flow = new Dinic(net.graph).maxFlow(net.source, net.sink);//lakukan dinic
        return flow >= net.totalPeople;//jika flow minimal sejumlah orang, maka bisa
    }

    /** bagian bisectionya
     * 
     * @return printable object Evacuation result, berupa string seperti format keluara
     */
    public EvacuationResult solve() throws IndexOutOfBoundsException, IllegalArgumentException{
        if (feasible(0)) return reconstruct(0);//cek apakah kondisi awal sudah langsung memenuhi (edgecase bahwa min time = 0)

        // cari R yang memungkinkan 
        int R = 1;
        boolean ok = feasible(R);
        while (!ok) {
            R *= 2;
            if(R == 16_384) throw new IllegalArgumentException("-1");
            ok = feasible(R);
        }
        // bisection 
        int L = (R == 1) ? 0 : R / 2;
        while (R - L > 1) {
            int mid = L + (R - L) / 2;
            // System.out.println("mid :" + mid + " " + feasible(mid));
            if (feasible(mid)) R = mid; else L = mid;
        }
        return reconstruct(R);//hasil bisectionya R, 
    }

    //pemangunan lagi graf time expanded dengan time limit k, dan penjalanan dinic
    private EvacuationResult reconstruct(int best) {
        FlowNetwork net = builder.timeLimit(best).build();
        new Dinic(net.graph).maxFlow(net.source, net.sink);

        List<EvacuationResult.RouteUse> uses = new ArrayList<>();
        for (RouteEdge re : net.routeEdges) {
            int f = re.edge.flow;   // kapasitas awal - residual
            if (f > 0) uses.add(new EvacuationResult.RouteUse(re.departTime, re.from, re.to, re.duration, f));
        }
        uses.sort((x, y) -> {//lambda function untuk sorting rute yang digunakan berdasarkan waktu lalu asal
            if(x.time != y.time){
                return x.time-y.time;   
            }else{
                return x.from-y.from;
            }
        });
        return new EvacuationResult(best, uses);
    }
}
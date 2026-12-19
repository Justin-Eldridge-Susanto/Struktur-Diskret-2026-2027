package Engine;

import Structures.Edge;
import Structures.FlowGraph;
import Structures.RouteEdge;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
//why did i dream of this, 
//handler untuk input dengan menggunakan design pattern builder readmore: https://www.geeksforgeeks.org/system-design/builder-design-pattern/
public class NetworkBuilder {
    private int n = -1;//jumlah simpul
    private List<int[]>[] adj;                            // adj[i] = {v(node terminal), d(waktu), a(kapasitas)}
    private final List<int[]> starts = new ArrayList<>(); //lokasi awal
    private final List<Integer> exits = new ArrayList<>();//lokasi terminal
    private int totalPeople = 0;//total orang
    private int maxDuration = 1;//durasi terbesar sebuahs isi
    private int timeLimit = 0;//maximal waktu untuk mencapai

    //fungsi buildernya
    public NetworkBuilder locations(int count) {//penambahan jumlah lokasi N
        this.n = count;
        this.adj = new List[count + 1];//type safety check, idk how to fix, butuh unchecked conversionn to conform to List<int[]>[]
        for (int i = 0; i <= count; i++) adj[i] = new ArrayList<>();
        return this;
    }

    public NetworkBuilder route(int u, int v, int duration, int capacity) {//penambahan sebuah sisi
        if (capacity <= 0) return this;
        maxDuration = Math.max(maxDuration, duration);
        adj[u].add(new int[]{v, duration, capacity});
        return this;
    }

    public NetworkBuilder start(int location, int people) {//penambahan sebuah titik awal
        starts.add(new int[]{location, people});
        totalPeople += people;
        return this;
    }

    public NetworkBuilder exit(int location) {//penambahan sebuah titik awal
        exits.add(location);
        return this;
    }

    public NetworkBuilder timeLimit(int k) {//batas waktu yang digunakan untuk generate time expanded graph 
        this.timeLimit = k;
        return this;
    }

    //baca input
    public NetworkBuilder read(){
        try(Scanner scanner = new Scanner(System.in)){//
            int N = scanner.nextInt();
            int M = scanner.nextInt();
            int K = scanner.nextInt();
            int T = scanner.nextInt();
            locations(N);
            for (int i = 0; i < M; i++) {
                int u = scanner.nextInt(), v = scanner.nextInt(), d = scanner.nextInt(), a = scanner.nextInt();
                route(u, v, d, a);
            }
            for (int i = 0; i < K; i++) {
                int loc = scanner.nextInt();
                int w = scanner.nextInt();
                start(loc, w);
            }
            for (int i = 0; i < T; i++) {
                int terminalNode = scanner.nextInt();
                exit(terminalNode);
            }
        }
        return this;
    }

    // proses pembuatan sebuah identifier unik untuk v(t)
    //NOTE: init cm buat pengaksesan cpt, drpd search yg O(n), nambahin kompleksitas buat tiap query, dimap supaya query bs jd O(1), dengan hashmap
    //ide dr hash map intinya cm infonya dihash, hash ini "unique" sehingga kl info di hash sangat dipastikan tidak ada hash yang sama untuk dua info berbeda, 
    // jd kl kt nyari info, dia tinggal hash, trs lgsg dpt infonya
    private Long key(int t, int v) {
        return ((long)t << 32) | v;//NOTE: ini bisa dilakukan karena pada suatu waktu t, hanya akan ada maksimal v node pada waktu tersebut, maka mapping ini tidak menyebabkan overlap
    }

    //pembantu pembuat time expanded node
    private int nodeFor(FlowGraph g, Map<Long, Integer> id, ArrayDeque<int[]> q, int v, int t) throws IndexOutOfBoundsException{
        Integer node = id.get(key(t, v));
        if (node == null) {
            node = g.addNode();
            id.put(key(t, v), node);
            q.add(new int[]{v, t});
        }
        return node;
    }

    //time expanded graph dengan batas k
    public FlowNetwork build() throws IndexOutOfBoundsException{
        final int k = timeLimit;
        FlowGraph g = new FlowGraph();//pembuatan flow graph baru
        int source = g.addNode();   // S*
        int sink = g.addNode();     // T*
        Map<Long, Integer> id = new HashMap<>();//penggunan key untuk ke node graf
        ArrayDeque<int[]> q = new ArrayDeque<>();//untuk bfs
        List<RouteEdge> routeEdges = new ArrayList<>();//ada konsiderasi untuk dipisah sih kyknya?

        // hubungkan S* ke semua lokasi awal 
        for (int[] s : starts) {
            int node = nodeFor(g, id, q, s[0], 0);
            g.addEdge(source, node, s[1]);
        }

        //lakukan bfs
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int u = cur[0], t = cur[1];
            int idU = id.get(key(t, u));

            // penambahan dari u(t) ke v(t+d) jiak t+d <k
            for (int[] r : adj[u]) {
                int v = r[0], d = r[1], a = r[2];
                if (t + d > k) continue;
                int idV = nodeFor(g, id, q, v, t + d);
                Edge e = g.addEdge(idU, idV, a);
                routeEdges.add(new RouteEdge(e, u, v, t, d));
            }

            //tambahkan juga kemungkinan jika harus menunggu
            if (t < k) {
                int idW = nodeFor(g, id, q, u, t + 1);
                g.addEdge(idU, idW, Integer.MAX_VALUE / 4);
            }
        }

        // untuk setiap v(t) dengan v adalah simpul terminal, maka sambungkan ke T*
        boolean[] isExit = new boolean[n + 1];
        for (int e : exits) isExit[e] = true;
        for (Map.Entry<Long, Integer> en : id.entrySet()) {
            int loc = (int)(en.getKey() & 0xffffffffL);
            if (isExit[loc]) g.addEdge(en.getValue(), sink, Integer.MAX_VALUE / 4);
        }

        return new FlowNetwork(g, source, sink, totalPeople, routeEdges);
    }
}
package Engine;

//imports
import Structures.Edge;//low coupling yayy:DD
import Structures.Graph;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;


//algortima dinic + bfs + dfs diambil hampir persis dengan algoritma dari gfg
//readmore: https://www.geeksforgeeks.org/dsa/dinics-algorithm-maximum-flow/
public class Dinic {
    private static final int INF = Integer.MAX_VALUE / 4;

    //attributes
    private final Graph g;
    private int[] level;

    //constructor
    public Dinic(Graph g) {
        this.g = g;
    }

    /** Mengembalikan aliran maksimum dari s ke t*/
    public int maxFlow(int s, int t) {
        if (s == t) return 0;

        int total = 0;
        // tambah aliran selama masih ada jalur dari s ke t
        while (bfs(s, t)) {
            // start[i] adalah indeks edge berikutnya yang akan dicoba dari i
            int[] start = new int[g.nodeCount()];
            int flow;
            while ((flow = sendFlow(s, INF, t, start)) > 0) {
                total += flow;
            }
        }
        return total;
    }

    /** memberi level pada setiap node
     * 
     * @param s start node (S*)
     * @param t terminal node (T*)
     * @return true jika ada rute dari s ke t
     */
    private boolean bfs(int s, int t) {
        //inisialisasi array
        level = new int[g.nodeCount()];//level[i] adalah level dari node i
        Arrays.fill(level, -1);//awalnya semuanya belum tercapai
        level[s] = 0;//s adalah satu satunya yang sudah tercapai

        ArrayDeque<Integer> q = new ArrayDeque<>();//queue untuk bfs
        q.add(s);
        while (!q.isEmpty()) {//bfs klasik
            int u = q.poll();
            for (Edge e : g.edgesFrom(u)) {
                if (level[e.v] < 0 && e.flow < e.C) {//jika belum ada level dan flownya masih belum max
                    level[e.v] = level[u] + 1;
                    q.add(e.v);
                }
            }
        }
        return level[t] >= 0;
    }

    //send flow seperti gfg
    private int sendFlow(int u, int flow, int t, int[] start) {
        if (u == t) return flow;

        List<Edge> edges = g.edgesFrom(u);
        for (; start[u] < edges.size(); start[u]++) {
            Edge e = edges.get(start[u]);
            if (level[e.v] == level[u] + 1 && e.flow < e.C) {
                int currFlow = Math.min(flow, e.C - e.flow);
                int tempFlow = sendFlow(e.v, currFlow, t, start);
                if (tempFlow > 0) {
                    g.push(e, tempFlow);
                    return tempFlow;
                }
            }
        }
        return 0;
    }
}
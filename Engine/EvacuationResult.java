package Engine;

import java.util.List;

//mengeluarkan output laporan rute dan waktu optimal
public class EvacuationResult {
    //innerclass seperti yang pada flownetwork untuk membantu mencatat catatan
    public static class RouteUse {
        public final int time, from, to, duration;
        public final int people;

        public RouteUse(int time, int from, int to, int duration, int people) {
            this.time = time;
            this.from = from;
            this.to = to;
            this.duration = duration;
            this.people = people;
        }
    }

    //attributes
    private final int minTime;
    private final List<RouteUse> uses;

    //constructor
    public EvacuationResult(int minTime, List<RouteUse> uses) {
        this.minTime = minTime;
        this.uses = uses;
    }

    //getter
    public int getMinTime() { 
        return minTime; 
    }
    public List<RouteUse> getUses() { 
        return uses; 
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Waktu minimum: %d\n",minTime));
        for (RouteUse u : uses) {
            sb.append(String.format("t=%d : %d -> %d (d=%d) : %d orang\n", u.time, u.from, u.to, u.duration, u.people));
        }
        return sb.toString();
    }
}

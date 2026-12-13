package Engine;

import java.util.List;

//mengeluarkan output laporan rute dan waktu optimal
public class EvacuationResult {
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

    private final boolean possible;
    private final int minTime;
    private final List<RouteUse> uses;

    private EvacuationResult(boolean possible, int minTime, List<RouteUse> uses) {
        this.possible = possible;
        this.minTime = minTime;
        this.uses = uses;
    }

    public static EvacuationResult of(int minTime, List<RouteUse> uses) {
        return new EvacuationResult(true, minTime, uses);
    }

    public boolean isPossible() { return possible; }
    public int getMinTime() { return minTime; }
    public List<RouteUse> getUses() { return uses; }

    @Override
    public String toString() {
        if (!possible) return "Evakuasi tidak mungkin dilakukan.";
        StringBuilder sb = new StringBuilder();
        sb.append("Waktu minimum: ").append(minTime).append('\n');
        sb.append("Rute yang digunakan (waktu berangkat, dari -> ke, durasi, jumlah orang):");
        for (RouteUse u : uses) {
            //TODO:FIX JANGAN APPEND SEMUA BEGO!!!
            sb.append("\nt=").append(u.time).append(" : ").append(u.from).append(" -> ").append(u.to)
              .append(" (d=").append(u.duration).append(") : ").append(u.people).append(" orang");
        }
        return sb.toString();
    }
}

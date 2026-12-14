package Engine;

import java.util.List;

//mengeluarkan output laporan rute dan waktu optimal
public class EvacuationResult {
    //inner class seperti yang pada flownetwork untuk membantu mencatat catatan
    //NOTE: Kyknya bisa dijadiin anak routeedge tp dia g butuh edgenya, blm kepikiran mending di null aja ato ngga edgenya
    public static class RouteUse{
        //attributes
        public final int time, from, to, duration;
        public final int people;
        
        //constructor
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

    /**untuk kembalian hasil solusi, seperti problem statement
     * 
     * @see java.lang.Object#toString()
     */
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

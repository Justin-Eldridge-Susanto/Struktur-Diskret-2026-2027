package Model;

import Engine.EvacuationSolver;
import Engine.NetworkBuilder;
public class Main {
    public static void main(String[] args) throws Exception {
        NetworkBuilder builder = new NetworkBuilder().read();
        EvacuationSolver solver = new EvacuationSolver(builder);
        System.out.println(solver.solve());
    }
}
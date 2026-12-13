package Model;

import Engine.EvacuationSolver;
import Engine.NetworkBuilder;
//woo tinggal manggil functionya aja yay:D
public class Main {
    public static void main(String[] args) throws Exception {
        NetworkBuilder builder = new NetworkBuilder().read();//une
        EvacuationSolver solver = new EvacuationSolver(builder);//deux
        System.out.println(solver.solve());//trois
        //et voila
    }
}
import core.Simulation;

import java.io.IOException;
import java.util.Scanner;

public class Program {
    public static void main(String args[]) throws IOException
    {
        Simulation simulation = new Simulation(10,10);
        simulation.startSimulation();
        Thread thread = new Thread(() -> simulation.pauseSimulation());
        thread.setDaemon(true);
        thread.start();


    }
}

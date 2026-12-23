import core.Simulation;
import models.WorldMap;

public class Program {
    private static final int MAP_WIDTHMAX = 10;
    private static final int MAP_HEIGHTMAX = 10;

    public static void main(String args[])
    {
        WorldMap map = new WorldMap(MAP_WIDTHMAX, MAP_HEIGHTMAX);
        Simulation simulation = new Simulation(map);
        simulation.startSimulation();
        Thread thread = new Thread(() -> simulation.pauseSimulation());
        thread.setDaemon(true);
        thread.start();
    }
}

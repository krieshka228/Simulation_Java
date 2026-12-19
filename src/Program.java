import core.Simulation;

public class Program {
    private static final int MAP_WIDTHMAX = 10;
    private static final int MAP_HEIGHTMAX = 10;

    public static void main(String args[])
    {
        Simulation simulation = new Simulation(MAP_WIDTHMAX, MAP_HEIGHTMAX);
        simulation.startSimulation();
        Thread thread = new Thread(() -> simulation.pauseSimulation());
        thread.setDaemon(true);
        thread.start();
    }
}

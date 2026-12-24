import core.Menu;
import core.Simulation;
import core.SimulationThread;
import models.WorldMap;

public class Program {
    private static final int MAP_WIDTHMAX = 10;
    private static final int MAP_HEIGHTMAX = 10;

    public static void main(String args[])
    {
        WorldMap map = new WorldMap(MAP_WIDTHMAX, MAP_HEIGHTMAX);
        Simulation simulation = new Simulation(map);
        SimulationThread manager = new SimulationThread(simulation);
        Menu menu = new Menu(manager);
        menu.startMenu();
    }
}

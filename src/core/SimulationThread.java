package core;

import java.io.IOException;
import java.util.Scanner;

public class SimulationThread extends Thread {
    private Simulation simulation;
    private volatile boolean running = false;
    private volatile boolean paused = false;
    private Thread simulationThread;
    private Thread inputThread;
    private Object pauseLock;
    private static final String PAUSE_SYMBOL = "p";
    public SimulationThread(Simulation simulation) {
        simulationThread = new Thread(this, "simulation-thread");
        this.simulation = simulation;
        pauseLock = new Object();
    }
    @Override
    public void run()
    {
        running = true;
        startInputListener();
        simulation.startSimulation();
        running = false;
    }
    private void startInputListener()
    {
        Scanner scanner = new Scanner(System.in);
        inputThread = new Thread(()->{
                    String input;
                    while(running){
                        input = scanner.nextLine().trim().toLowerCase();
                        if(input.equals(PAUSE_SYMBOL))
                        {
                            simulation.pauseSimulation();
                        }
                    }

        }, "input-listener");
        inputThread.setDaemon(true);
        inputThread.start();
    }
}

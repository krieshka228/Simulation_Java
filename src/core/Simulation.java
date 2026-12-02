package core;

import Actions.InitActions;
import Actions.TurnActions;
import models.WorldMap;
import models.creature.Herbivore;
import models.creature.Predator;
import utils.EntitySpawner;
import utils.PathFinder;
import utils.Renderer;

import java.io.IOException;

public class Simulation implements Runnable {
    private WorldMap map;
    private Renderer renderer;
    private PathFinder pathFinder = new PathFinder();
    private InitActions initActions;
    private TurnActions turnActions;
    private Thread simulationThread;
    private volatile boolean running;
    private volatile boolean paused;
    private Object pauseLock;
    private static final int ENTER_SYMBOL = 10;

    public Simulation(int xMax, int yMax) {
        map = new WorldMap(xMax, yMax);
        renderer = new Renderer(map);
        EntitySpawner entitySpawner = new EntitySpawner(map);
        initActions = new InitActions(map, entitySpawner, pathFinder);
        turnActions = new TurnActions(map,pathFinder,renderer);
        simulationThread = new Thread(this);
        running = false;
        paused = false;
        pauseLock = new Object();
    }
    public void run()
    {
        initActions.execute();
        renderer.drawMap();
        while(running && !isGameOver())
        {
            nextTurn();
            renderer.drawMap();
            if(paused)
            {
                synchronized (pauseLock)
                {
                    try {
                        pauseLock.wait();
                    }catch (InterruptedException e)
                    {
                       return;
                    }
                }
            }
        }
    }

    public void startSimulation()
    {
        running = true;
        simulationThread.start();
    }
    public void setPaused()
    {
        if(paused)
        {
            paused = false;
            synchronized (pauseLock)
            {
                pauseLock.notifyAll();
            }
        }
        else
        {
            paused = true;
        }
    }
    private void nextTurn()
    {
        turnActions.execute();
    }
    private boolean isGameOver() {
        boolean herbIsOver = true;
        boolean predIsOver = true;
        var entities = map.getEntityes();
        for (var e : entities) {
            if (Herbivore.class.isInstance(e)) {
                herbIsOver = false;
            }
            else if (Predator.class.isInstance(e)) {
                predIsOver = false;
            }
        }
        return herbIsOver || predIsOver;
    }
    public void pauseSimulation() throws IOException {
            int input;
            while(true)
            {
                if(running) {

                    input = System.in.read();
                    if (input == ENTER_SYMBOL) {
                        setPaused();
                    }
                }
                else
                {
                    return;
                }
            }

        }
    }

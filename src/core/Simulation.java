package core;

import actions.InitActions;
import actions.TurnActions;
import models.WorldMap;
import models.creature.Herbivore;
import models.creature.Predator;
import utils.EntitySpawner;
import utils.WorldMapRenderer;

import java.io.IOException;

public class Simulation implements Runnable {
    private WorldMap map;
    private InitActions initActions;
    private TurnActions turnActions;
    private Thread simulationThread;
    private volatile boolean running;
    private volatile boolean paused;
    private Object pauseLock;
    private static final int ENTER_SYMBOL = 10;
    public static int counter;

    public Simulation(int mapWidthMax, int mapHeightMax) {
        map = new WorldMap(mapWidthMax, mapHeightMax);
        initActions = new InitActions(map);
        turnActions = new TurnActions(map);
        simulationThread = new Thread(this);
        running = false;
        paused = false;
        pauseLock = new Object();
    }
    public void run()
    {
        counter = 0;
        initActions.execute();
        while(running)
        {
            nextTurn();
            WorldMapRenderer.render(map);
            counter++;
            if(isGameOver())
            {
                running = false;
                continue;
            }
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
        for (var entity : entities) {
            if (Herbivore.class.isInstance(entity)) {
                herbIsOver = false;
            }
            else if (Predator.class.isInstance(entity)) {
                predIsOver = false;
            }
        }
        return herbIsOver || predIsOver;
    }
    public void pauseSimulation(){
            int input;
            while(running)
            {
                try {
                    input = System.in.read();
                }catch (IOException e)
                {
                    return;
                }

                if (input == ENTER_SYMBOL) {
                    setPaused();
                }
            }

        }
    }

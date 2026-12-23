package core;

import actions.Action;
import actions.initWorldMapAction;
import actions.creatureTurnActions;
import models.WorldMap;
import models.creature.Herbivore;
import models.creature.Predator;
import utils.WorldMapRenderer;

import java.io.IOException;
import java.util.List;

public class Simulation implements Runnable {
    private WorldMap map;
    private Thread simulationThread;
    private volatile boolean running;
    private volatile boolean paused;
    private Object pauseLock;
    private static final int ENTER_SYMBOL = 10;
    private static final String TEXT_FOR_PAUSE = "Нажмите enter для паузы или запуска симуляции.";
    private static final String TEXT_FOR_COUNTER = "Ход: ";
    public static int counter;
    private static final int TIME_PAUSE = 1000;
    private final List<Action> initActions = List.of(new initWorldMapAction(map));
    private final List<Action> turnActions = List.of(new creatureTurnActions(map));

    public Simulation(WorldMap map) {
        this.map = map;
        simulationThread = new Thread(this);
        running = false;
        paused = false;
        pauseLock = new Object();
        executeActions(initActions);
    }
    @Override
    public void run()
    {
        counter = 0;
        while(running)
        {
            nextTurn();
            WorldMapRenderer.render(map);
            printInfo();
            startPause();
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
        executeActions(turnActions);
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
    private void printInfo()
    {
        System.out.println();
        System.out.println(TEXT_FOR_COUNTER + Simulation.counter);
        System.out.println(TEXT_FOR_PAUSE);
    }
    private  void startPause()
    {
        try {
            Thread.sleep(TIME_PAUSE);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    private void executeActions(List<Action> actions)
    {
        for(Action action : actions)
        {
            action.execute();
        }
    }
    }

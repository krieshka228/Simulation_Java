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

public class Simulation{
    private WorldMap map;
    private static final int ENTER_SYMBOL = 10;
    private static final String TEXT_FOR_PAUSE = "Нажмите enter для паузы или запуска симуляции.";
    private static final String TEXT_FOR_COUNTER = "Ход: ";
    public static int counter;
    private static final int TIME_PAUSE = 1000;
    private final List<Action> initActions;
    private final List<Action> turnActions;
    private boolean isRunning;

    public Simulation(WorldMap map) {
        this.map = map;
        initActions = List.of(new initWorldMapAction(map));
        turnActions = List.of(new creatureTurnActions(map));
        executeActions(initActions);
    }

    public void startSimulation()
    {
        isRunning = true;
        counter = 0;
        while(isRunning) {
            if (isGameOver()) {
            isRunning = false;
            continue;
        }
            nextTurn();
            WorldMapRenderer.render(map);
            printInfo();
            startPause();
            counter++;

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
            if(isRunning)
            {
                isRunning = false;
            }
            if(!isRunning)
            {
                isRunning = true;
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

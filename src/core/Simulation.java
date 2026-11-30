package core;
import java.util.*;

import Actions.Action;
import Actions.initActions;
import Actions.turnActions;
import models.*;
import models.creature.Creature;
import models.creature.Herbivore;
import models.creature.Predator;

public class Simulation {
    private WorldMap map;
    private Renderer renderer;
    private PathFinder pathFinder = new PathFinder();
    private initActions initActions;
    private turnActions  turnActions;

    public Simulation(int xMax, int yMax) {
        map = new WorldMap(xMax, yMax);
        renderer = new Renderer(map);
        EntitySpawner entitySpawner = new EntitySpawner(map);
        initActions = new initActions(map, entitySpawner, pathFinder);
        turnActions = new turnActions(map,pathFinder,renderer);
    }

    public void startSimulation() {
        initActions.execute();
        renderer.drawMap();
        while (!isGameOver())
        {
            stopSimulation();
            nextTurn();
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
    private void stopSimulation()
    {
        Scanner scanner = new Scanner(System.in);
        String str = scanner.nextLine();
    }
}
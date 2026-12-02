package Actions;

import models.WorldMap;
import utils.EntitySpawner;
import utils.PathFinder;

public class InitActions implements Action
{
    private WorldMap map;
    private EntitySpawner entitySpawner;
    private PathFinder pathFinder;

    public InitActions(WorldMap map, EntitySpawner entitySpawner, PathFinder pathFinder)
    {
        this.entitySpawner = entitySpawner;
        this.map = map;
        this.pathFinder = pathFinder;
    }

    public void execute()
    {
        initMap();
    }
    private void initMap()
    {
        int k = 0;
        do {
            map.clearMap();
            entitySpawner.spawnStaticObjects();
            entitySpawner.spawnHerbivore();
            entitySpawner.spawnPredator();
            k++;
            System.out.println(k);
        }while (!pathFinder.isValidSpawn(map));
    }



}

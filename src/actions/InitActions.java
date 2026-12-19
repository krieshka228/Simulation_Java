package actions;

import models.WorldMap;
import utils.EntitySpawner;
import utils.BfsPathFinder;

import static utils.WorldMapUtils.clearMap;

public class InitActions implements Action
{
    private WorldMap map;

    public InitActions(WorldMap map)
    {
        this.map = map;
    }

    public void execute()
    {
        initMap();
    }
    private void initMap()
    {
        do {
            clearMap(map);
            EntitySpawner.spawnStaticObjects(map);
            EntitySpawner.spawnHerbivore(map);
            EntitySpawner.spawnPredator(map);

        }while (!BfsPathFinder.isValidSpawn(map));
    }



}

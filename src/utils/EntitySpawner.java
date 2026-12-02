package utils;

import config.SimulationConfig;
import models.WorldMap;
import models.*;

import java.util.Random;

public class EntitySpawner
{
    private WorldMap map;
    public EntitySpawner(WorldMap map)
    {
        this.map = map;
    }

    public void spawnStaticObject(EntityType type)
    {
        Random random = new Random();
        int count = 1 + random.nextInt(getMaxQuantityStaticObject());
        for(int i = 0; i < count; i++)
        {
            spawnEntity(type);
        }
    }
    public void spawnStaticObjects()
    {
        spawnStaticObject(EntityType.ROCK);
        spawnStaticObject(EntityType.GRASS);
        spawnStaticObject(EntityType.TREE);
    }
    public void spawnGrass() { spawnEntity(EntityType.GRASS); }
    public void spawnHerbivore()
    {
        spawnEntity(EntityType.HERBIVORE);
    }
    public void spawnPredator()
    {
        spawnEntity(EntityType.PREDATOR);
    }
    public void spawnEntity(EntityType type)
    {
        var emptyPositions = map.getEmptyPos();
        if(emptyPositions.size() > 0)
        {
            Random random = new Random();
            var pos = emptyPositions.get(random.nextInt(emptyPositions.size()));
            map.addEntity(pos, type);
        }
    }
    private int getMaxQuantityStaticObject()
    {
        return (int)(map.xMax * map.yMax * SimulationConfig.FILL_RATIO / 3);
    }
}

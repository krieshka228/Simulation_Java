package utils;

import models.WorldMap;
import models.*;

import java.util.Random;

import static utils.WorldMapUtils.getEmptyPos;

public final class EntitySpawner
{
    public static final double FILL_RATIO  = 0.3;

    public static void spawnStaticObject(EntityType type, WorldMap map)
    {
        Random random = new Random();
        int count = 1 + random.nextInt(getMaxQuantityStaticObject(map));
        for(int i = 0; i < count; i++)
        {
            spawnEntity(type, map);
        }
    }
    public static void spawnStaticObjects(WorldMap map)
    {
        spawnStaticObject(EntityType.ROCK, map);
        spawnStaticObject(EntityType.GRASS, map);
        spawnStaticObject(EntityType.TREE, map);
    }
    public static void spawnGrass(WorldMap map) { spawnEntity(EntityType.GRASS, map); }
    public static void spawnHerbivore(WorldMap map)
    {
        spawnEntity(EntityType.HERBIVORE, map);
    }
    public  static void spawnPredator(WorldMap map)
    {
        spawnEntity(EntityType.PREDATOR, map);
    }
    public static void spawnEntity(EntityType type, WorldMap map)
    {
        Entity entity = EntityFactory.create(type);
        var emptyPositions = getEmptyPos(map);
        if(emptyPositions.size() > 0)
        {
            Random random = new Random();
            var pos = emptyPositions.get(random.nextInt(emptyPositions.size()));
            map.addEntity(pos, entity);
        }
    }
    private static int getMaxQuantityStaticObject(WorldMap map)
    {
        return (int)(map.getWidth() * map.getHeight() * FILL_RATIO / 3);
    }
}

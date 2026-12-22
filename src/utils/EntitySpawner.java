package utils;

import core.Simulation;
import models.WorldMap;
import models.*;
import models.creature.Herbivore;
import models.creature.Predator;

import java.util.Random;

import static utils.WorldMapUtils.getEmptyPos;

public final class EntitySpawner
{
    private static final int HP_HERBIVORE = 10;
    private static final int HP_PREDATOR = 10;
    private static final int MOVE_SPEED_HERBIVORE = 1;
    private static final int MOVE_SPEED_PREDATOR = 1;
    private static final int DAMAGE_PREDATOR = 10;

    public static final double FILL_RATIO  = 0.3;
    private EntitySpawner() {}
    public static void spawnStaticObject(Entity entity, WorldMap map)
    {
        Random random = new Random();
        int count = 1 + random.nextInt(getMaxQuantityStaticObject(map));
        for(int i = 0; i < count; i++)
        {
            spawnEntity(entity, map);
        }
    }
    public static void spawnStaticObjects(WorldMap map)
    {
        spawnStaticObject(new Grass(), map);
        spawnStaticObject(new Rock(), map);
        spawnStaticObject(new Tree(), map);
    }
    public static void spawnGrass(WorldMap map) { spawnEntity(new Grass(), map); }
    public static void spawnHerbivore(WorldMap map)
    {
        spawnEntity(new Herbivore(HP_HERBIVORE, MOVE_SPEED_HERBIVORE), map);
    }
    public  static void spawnPredator(WorldMap map)
    {
        spawnEntity(new Predator(HP_PREDATOR, DAMAGE_PREDATOR, MOVE_SPEED_PREDATOR), map);
    }
    public static void spawnEntity(Entity entity, WorldMap map)
    {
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

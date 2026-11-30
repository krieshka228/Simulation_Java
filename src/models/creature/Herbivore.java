package models.creature;

import config.SimulationConfig;
import core.EntitySpawner;
import core.WorldMap;
import models.Entity;
import models.EntityType;
import models.Grass;

public final class Herbivore extends Creature
{
    private final static String HERBIVORE_SYMBOL = "🐰";

    public Herbivore(int hp, int moveSpeed)
    {
        super(hp, HERBIVORE_SYMBOL, moveSpeed);
    }


    public EntityType getType()
    {
        return EntityType.HERBIVORE;
    }
    public void takeDamage()
    {
        var newHp = getHp() - SimulationConfig.DAMAGE_PREDATOR;
        setHp(newHp);
    }
    public void makeBite(Entity entity, WorldMap map, EntitySpawner entitySpawner)
    {
        var currentHp = getHp();
        var newHp = currentHp + SimulationConfig.DAMAGE_PREDATOR;
        if(newHp > SimulationConfig.HP_HERBIVORE)
        {
            setHp(SimulationConfig.HP_HERBIVORE);
            map.removeEntity(entity);
            entitySpawner.spawnGrass();
            entitySpawner.spawnHerbivore();
        }
        else
        {
            setHp(newHp);
        }
    }
}

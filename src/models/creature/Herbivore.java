package models.creature;

import config.SimulationConfig;
import utils.EntitySpawner;
import models.WorldMap;
import models.Entity;
import models.EntityType;

public final class Herbivore extends Creature
{

    public Herbivore(int hp, int moveSpeed)
    {
        super(hp,moveSpeed);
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

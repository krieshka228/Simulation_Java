package models.creature;

import utils.EntitySpawner;
import models.WorldMap;
import models.Entity;
import models.EntityType;

public final class Herbivore extends Creature
{
    private static final int HP_HERBIVORE = 20;
    private final int DAMAGE_PREDATOR = 10;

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
        var newHp = getHp() - DAMAGE_PREDATOR;
        setHp(newHp);
    }
    public void makeBite(Entity entity, WorldMap map)
    {
        var currentHp = getHp();
        var newHp = currentHp + DAMAGE_PREDATOR;
        if(newHp > HP_HERBIVORE)
        {
            setHp(HP_HERBIVORE);
            map.removeEntity(entity);
            EntitySpawner.spawnGrass(map);
            EntitySpawner.spawnHerbivore(map);
        }
        else
        {
            setHp(newHp);
        }
    }
}

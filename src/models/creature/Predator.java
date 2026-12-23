package models.creature;

import utils.BfsPathFinder;
import utils.CreatureUtils;
import utils.EntitySpawner;
import models.WorldMap;
import models.Entity;

import static utils.CreatureUtils.creatureGoEat;

public final class Predator extends Creature
{
    private static final int DAMAGE_FOR_PREDATOR = 1;
    private static final int HP_PREDATOR = 20;
    private final int DAMAGE_PREDATOR = 10;
    private int damage;
    public Predator(int hp, int damage,int moveSpeed)
    {
        super(hp, moveSpeed);
        this.damage = damage;
    }
    public int getDamage()
    {
        return damage;
    }

    public void takeDamage(WorldMap map)
    {
        var nextHp = getHp() - DAMAGE_FOR_PREDATOR;
        if(nextHp <= 0)
        {
            map.removeEntity(this);
            return;
        }
        setHp(nextHp);
    }
    public void makeBite(Entity entity, WorldMap map) {
        var currentHp = getHp();
        var targetHerbivore = (Herbivore) entity;
        var nextHp = currentHp + DAMAGE_PREDATOR;
        if (nextHp > HP_PREDATOR) {
            targetHerbivore.takeDamage(map);
            setHp(HP_PREDATOR);
            map.removeEntity(targetHerbivore);
            EntitySpawner.spawnPredator(map);
        } else
        {
            targetHerbivore.takeDamage(map);
            setHp(nextHp);
        }
    }
    @Override
    public void makeMove(WorldMap map)
    {
        if(creatureGoEat(this, map))
        {
            return;
        }
        var path = BfsPathFinder.find(map,this, Herbivore.class);
        for (int i = 0; i < getMoveSpeed(); i++) {
            if(!path.isEmpty()) {
                var onePos = path.removeFirst();
                map.setPos(this, onePos);
                takeDamage(map);
            }
        }
    }

}

package models.creature;

import utils.EntitySpawner;
import models.WorldMap;
import models.Entity;
import models.EntityType;

public final class Predator extends Creature
{
    private static final int DAMAGE_FOR_PREDATOR = 2;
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

    public EntityType getType()
    {
        return EntityType.PREDATOR;
    }

    public void takeDamage()
    {
        var newHp = getHp() - DAMAGE_FOR_PREDATOR;
        setHp(newHp);
    }
    public void makeBite(Entity entity, WorldMap map) {
        var currentHp = getHp();
        var targetHerbivore = (Herbivore) entity;
        var newHp = currentHp + DAMAGE_PREDATOR;
        if (newHp > HP_PREDATOR) {
            targetHerbivore.takeDamage();
            setHp(HP_PREDATOR);
            map.removeEntity(targetHerbivore);
            EntitySpawner.spawnPredator(map);
        } else
        {
            targetHerbivore.takeDamage();
            setHp(newHp);
        }
    }
    @Override
    public void makeMove(WorldMap map)
    {
        var path = getPath();
        for(int i = 0; i < this.getMoveSpeed(); i++)
        {
            var onePos = path.removeFirst();
            map.setPos(this, onePos);
            takeDamage();
        }
    }
}

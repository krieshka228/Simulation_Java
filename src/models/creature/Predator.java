package models.creature;

import config.SimulationConfig;
import core.EntitySpawner;
import core.WorldMap;
import models.Entity;
import models.EntityType;
import models.Grass;
import models.Position;

import java.util.List;

public final class Predator extends Creature
{
    private final static String PREDATOR_SYMBOL = "🐺";

    private int damage;
    public Predator(int hp, int damage,int moveSpeed)
    {
        super(hp, PREDATOR_SYMBOL, moveSpeed);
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
        var newHp = getHp() - SimulationConfig.DAMAGE_FOR_PREDATOR;
        setHp(newHp);
    }
    public void makeBite(Entity entity, WorldMap map, EntitySpawner entitySpawner) {
        var currentHp = getHp();
        var targetHerbivore = (Herbivore) entity;
        var newHp = currentHp + SimulationConfig.DAMAGE_PREDATOR;
        if (newHp > SimulationConfig.HP_PREDATOR) {
            targetHerbivore.takeDamage();
            setHp(SimulationConfig.HP_PREDATOR);
            map.removeEntity(targetHerbivore);
            entitySpawner.spawnPredator();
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
            map.putPos(this, onePos);
            takeDamage();
        }
    }
}

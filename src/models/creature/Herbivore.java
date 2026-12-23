package models.creature;

import models.Grass;
import utils.BfsPathFinder;
import utils.CreatureUtils;
import utils.EntitySpawner;
import models.WorldMap;
import models.Entity;
import static utils.CreatureUtils.creatureGoEat;

public final class Herbivore extends Creature
{
    private static final int HP_HERBIVORE = 20;
    private static final int DAMAGE_PREDATOR = 10;

    public Herbivore(int hp, int moveSpeed)
    {
        super(hp,moveSpeed);
    }


    public void takeDamage(WorldMap map)
    {
        var nextHp = getHp() - DAMAGE_PREDATOR;
        setHp(nextHp);
    }
    public void makeBite(Entity entity, WorldMap map)
    {
        var currentHp = getHp();
        var nextHp = currentHp + DAMAGE_PREDATOR;
        if(nextHp > HP_HERBIVORE)
        {
            setHp(HP_HERBIVORE);
            map.removeEntity(entity);
            EntitySpawner.spawnGrass(map);
            EntitySpawner.spawnHerbivore(map);
        }
        else
        {
            map.removeEntity(entity);
            EntitySpawner.spawnGrass(map);
            setHp(nextHp);
        }

    }
    public void makeMove(WorldMap map)
    {
        if(creatureGoEat(this, map))
        {
            return;
        }
        var path = BfsPathFinder.find(map,this, Grass.class);

            for (int i = 0; i < getMoveSpeed(); i++) {
                if(!path.isEmpty()) {
                    var onePos = path.removeFirst();
                    map.setPos(this, onePos);
            }
        }
    }
}

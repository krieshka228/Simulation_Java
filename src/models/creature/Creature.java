package models.creature;

import utils.EntitySpawner;
import models.WorldMap;
import models.Entity;
import models.Position;

import java.util.List;

public abstract class Creature extends Entity
{
    private int hp;
    private int moveSpeed;
    public Creature(int hp, int moveSpeed)
    {
        this.hp = hp;
        this.moveSpeed = moveSpeed;
    }
    public int getHp()
    {
        return hp;
    }
    public void setHp(int newHp)
    {
        hp = newHp;
    }
    public int getMoveSpeed()
    {
        return moveSpeed;
    }
    public void setMoveSpeed(int newMoveSpeed)
    {
        moveSpeed = newMoveSpeed;
    }
    public abstract void makeMove(WorldMap map);
    public abstract void takeDamage(WorldMap map);
    public abstract void makeBite(Entity entity, WorldMap map);
}

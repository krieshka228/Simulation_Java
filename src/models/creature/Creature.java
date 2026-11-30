package models.creature;

import core.EntitySpawner;
import core.WorldMap;
import models.Entity;
import models.EntityType;
import models.Position;

import java.util.List;

public abstract class Creature extends Entity
{
    private int hp;
    private int moveSpeed;
    private List<Position> path;
    public Creature(int hp, String symbol, int moveSpeed)
    {
        super(symbol);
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
    public List<Position> getPath(){ return  path; }
    public void setPath(List<Position> newPath) { path = newPath; }
    public void setMoveSpeed(int newMoveSpeed)
    {
        moveSpeed = newMoveSpeed;
    }
    public void makeMove(WorldMap map)
    {
        var path = getPath();
        for(int i = 0; i < moveSpeed; i++)
        {
            var onePos = path.removeFirst();
            map.putPos(this, onePos);
        }
    }
    public abstract void takeDamage();
    public abstract void makeBite(Entity entity, WorldMap map, EntitySpawner entitySpawner);
}

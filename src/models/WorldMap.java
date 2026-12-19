package models;

import java.util.*;

public class WorldMap {
    private Map<Position, Entity> entityesByPosition = new HashMap<>();
    private final int width;
    private final int height;

    public WorldMap(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public Entity GetEntity(Position position) {
        return entityesByPosition.get(position);
    }

    public void addEntity(Position position, Entity entity) {
        entityesByPosition.put(position, entity);
    }

    public void setPos(Entity entity, Position newPos) {
        var pos = GetPosEntity(entity);
        entityesByPosition.remove(pos);
        entityesByPosition.put(newPos, entity);
    }

    public Optional<Position> GetPosEntity(Entity entity) {
        for (var key : entityesByPosition.entrySet()) {
            var value = key.getValue();
            if (value.equals(entity)) {
                Optional<Position> pos = Optional.ofNullable(key.getKey());
                if(pos.isEmpty())
                {
                    return Optional.empty();
                }
                else
                {
                    return pos;
                }
            }
        }
        return Optional.empty();
    }

    public List<Entity> getEntityes() {
        List<Entity> entities = new ArrayList<>();
        for (var set : entityesByPosition.entrySet()) {
            entities.add(set.getValue());
        }
        return entities;
    }

    public void removeEntity(Entity entity) {
        entityesByPosition.remove(GetPosEntity(entity));
    }

    public <T extends Entity> List<T> getEntityOfType(Class<T> clazz)
    {
        List<Entity> entities = getEntityes();
        List<T> targetEntities = new ArrayList<>();
        for(var entity : entities)
        {
            if(clazz.isInstance(entity))
            {
                targetEntities.add(clazz.cast(entity));
            }
        }
        return targetEntities;
    }
    public int getWidth()
    {
        return width;
    }
    public int getHeight()
    {
        return height;
    }
}


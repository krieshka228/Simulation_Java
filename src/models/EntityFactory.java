package models;

import models.creature.Herbivore;
import models.creature.Predator;

public class EntityFactory
{
    private static final int HP_HERBIVORE = 20;
    private static final int MOVE_SPEED_HERBIVORE = 1;
    private static final int MOVE_SPEED_PREDATOR = 1;
    private static final int DAMAGE_PREDATOR = 10;
    private static final int HP_PREDATOR = 20;
    public static Entity create(EntityType type)
    {
        return switch (type)
        {
            case HERBIVORE -> new Herbivore(HP_HERBIVORE, MOVE_SPEED_HERBIVORE);
            case PREDATOR -> new Predator(HP_PREDATOR, DAMAGE_PREDATOR, MOVE_SPEED_PREDATOR);
            case GRASS -> new Grass();
            case ROCK -> new Rock();
            case TREE -> new Tree();
            default -> throw new IllegalArgumentException("Unknown entity type:" + type);
        };
    }
}

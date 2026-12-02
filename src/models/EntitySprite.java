package models;

import config.SimulationConfig;
import models.creature.Herbivore;
import models.creature.Predator;

public enum EntitySprite
{
    H("🐰"),
    P("🐺"),
    G("🌿"),
    R("🗿"),
    T("🌳");

    private final String symbol;
    EntitySprite(String symbol)
    {
        this.symbol = symbol;
    }
    public String symbol()
    {
        return symbol;
    }
    @Override
    public String toString()
    {
        return  symbol;
    }
    public static EntitySprite getSymbol(EntityType type)
    {
        return switch (type)
        {
            case HERBIVORE -> H;
            case PREDATOR -> P;
            case GRASS -> G;
            case ROCK -> R;
            case TREE -> T;
            default -> throw new IllegalArgumentException("Unknown entity type:" + type);
        };
    }
}

package utils;

import models.*;
import models.creature.Herbivore;
import models.creature.Predator;

import static models.EntitySprite.*;

public final class SpriteFactory {
    private SpriteFactory() {}
    public static EntitySprite getSymbol(Entity entity)
    {
        return switch (entity)
        {
            case Herbivore h -> H;
            case Predator p -> P;
            case Grass g -> G;
            case Rock r -> R;
            case Tree t -> T;
            default -> throw new IllegalArgumentException("Unknown entity:" + entity);
        };
    }
}

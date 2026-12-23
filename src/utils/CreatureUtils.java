package utils;

import models.Grass;
import models.Position;
import models.WorldMap;
import models.creature.Creature;
import models.creature.Herbivore;
import models.creature.Predator;

import java.util.List;

public final class CreatureUtils {
    private CreatureUtils(){}
    public static  boolean creatureGoEat(Creature creature, WorldMap map)
    {
        var neiborghsPos = BfsPathFinder.getNeighbors(map.GetPosEntity(creature).get());
        if(Herbivore.class.isInstance(creature))
        {
            var currentHerbivore = (Herbivore) creature;
            if(goHerbivoreEat(neiborghsPos, currentHerbivore, map))
            {
                return true;
            }
        }
        if(Predator.class.isInstance(creature))
        {
            var currentPredator = (Predator) creature;
            if(goPredatorEat(neiborghsPos,currentPredator, map))
            {
                return true;
            }
        }
        return false;
    }
    private static boolean goHerbivoreEat(List<Position> neiborghsPos, Herbivore currentHerbivore, WorldMap map)
    {
        for(var neibghPos : neiborghsPos)
        {
            var neibgh = map.GetEntity(neibghPos);
            if(Grass.class.isInstance(neibgh))
            {
                currentHerbivore.makeBite(neibgh, map);
                return true;
            }
        }
        return false;
    }
    private static boolean goPredatorEat(List<Position> neiborghsPos, Predator currentPredator, WorldMap map)
    {
        for(var neibghPos : neiborghsPos)
        {
            var neibgh = map.GetEntity(neibghPos);
            if(Herbivore.class.isInstance(neibgh))
            {
                currentPredator.makeBite(neibgh, map);
                return true;
            }
        }
        return false;
    }
}

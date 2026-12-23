package actions;

import models.Position;
import utils.BfsPathFinder;
import models.WorldMap;
import models.Entity;
import models.Grass;
import models.creature.Creature;
import models.creature.Herbivore;
import models.creature.Predator;

import java.util.ArrayList;
import java.util.List;

public class TurnActions implements Action
{
    private WorldMap map;
    private List<Herbivore>  herbivores;
    private List<Predator>  predators;
    private List<Creature> creatures;
    public TurnActions(WorldMap map)
    {
        this.map = map;
    }
    public void execute()
    {
        makeMoves();
    }

    private void makeMoves()
    {
        herbivores = map.getEntityOfType(Herbivore.class);
        predators = map.getEntityOfType(Predator.class);
        creatures = new ArrayList<>(herbivores.size() + predators.size());
        creatures.addAll(herbivores);
        creatures.addAll(predators);
        for(var creature : creatures)
        {
            if(goEat(creature))
            {
                continue;
            }
            creature.makeMove(map);
        }

    }
    private boolean goEat(Creature creature)
    {
        var neiborghsPos = BfsPathFinder.getNeighbors(map.GetPosEntity(creature).get());
        if(Herbivore.class.isInstance(creature))
        {
            var currentHerbivore = (Herbivore) creature;
            if(goHerbivoreEat(neiborghsPos, currentHerbivore))
            {
                return true;
            }
        }
        if(Predator.class.isInstance(creature))
        {
            var currentPredator = (Predator) creature;
            if(goPredatorEat(neiborghsPos,currentPredator))
            {
                return true;
            }
        }
        return false;
    }
    private boolean goHerbivoreEat(List<Position> neiborghsPos, Herbivore currentHerbivore)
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
    private boolean goPredatorEat(List<Position> neiborghsPos, Predator currentPredator)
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

package actions;

import utils.EntitySpawner;
import utils.BfsPathFinder;
import models.WorldMap;
import models.Entity;
import models.EntityType;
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
    private List<Grass> grasses;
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
        grasses = map.getEntityOfType(Grass.class);
        creatures = new ArrayList<>(herbivores.size() + predators.size());
        creatures.addAll(herbivores);
        creatures.addAll(predators);
        for(var creature : creatures)
        {
            addPathForCreatures();
            if(creature.getPath() != null && creature.getPath().size() > 0)
            {
                creature.makeMove(map);
            }
            goEat(creature);
        }

    }
    private int addPath(Creature currentCreature, Entity targetEntity, int min)
    {
        var start = map.GetPosEntity(currentCreature).get();
        var end = map.GetPosEntity(targetEntity).get();
        var path = BfsPathFinder.find(map, start, end);
        if(path != null && path.size() < min)
        {
            min = path.size();
            currentCreature.setPath(path);
        }
        return min;
    }
    private void addPathForHerb()
    {
        for(var herbivore : herbivores)
        {
            int min = Integer.MAX_VALUE;
            for(var grass : grasses)
            {
                min = addPath(herbivore, grass, min);
            }
        }
    }
    private void addPathForPred()
    {
        for(var predator : predators)
        {
            int min = Integer.MAX_VALUE;
            for(var herbivore : herbivores)
            {
                min = addPath(predator, herbivore, min);
            }
        }
    }
    private void addPathForCreatures()
    {
        addPathForHerb();
        addPathForPred();
    }
    private void goEat(Creature creature)
    {
        var neiborghsPos = BfsPathFinder.getNeighbors(map.GetPosEntity(creature).get());
        if(creature.getType() == EntityType.HERBIVORE)
        {
            var currentHerbivore = (Herbivore) creature;
            for(var neibghPos : neiborghsPos)
            {
                var neibgh = map.GetEntity(neibghPos);
                if(Grass.class.isInstance(neibgh))
                {
                    currentHerbivore.makeBite(neibgh, map);
                }
            }
        }
        if(creature.getType() == EntityType.PREDATOR)
        {
            var currentPredator = (Predator) creature;
            for(var neibghPos : neiborghsPos)
            {
                var neibgh = map.GetEntity(neibghPos);
                if(Herbivore.class.isInstance(neibgh))
                {
                    currentPredator.makeBite(neibgh, map);
                }
            }
        }

    }




}

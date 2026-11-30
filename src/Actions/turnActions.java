package Actions;

import core.EntitySpawner;
import core.PathFinder;
import core.Renderer;
import core.WorldMap;
import models.Entity;
import models.EntityType;
import models.Grass;
import models.Position;
import models.creature.Creature;
import models.creature.Herbivore;
import models.creature.Predator;

import java.util.ArrayList;
import java.util.List;

public class turnActions implements Action
{
    private WorldMap map;
    private PathFinder pathFinder;
    private List<Herbivore>  herbivores;
    private List<Predator>  predators;
    private List<Grass> grasses;
    private Renderer renderer;
    private List<Creature> creatures;
    private EntitySpawner entitySpawner;
    public turnActions(WorldMap map, PathFinder pathFinder, Renderer renderer)
    {
        this.map = map;
        this.renderer = renderer;
        this.pathFinder = pathFinder;
        this.entitySpawner = new EntitySpawner(map);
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
        renderer.drawMap();

    }
    private int addPath(Creature currentCreature, Entity targetEntity, int min)
    {
        var start = map.tryGetPosEntity(currentCreature);
        var end = map.tryGetPosEntity(targetEntity);
        var path = pathFinder.bfs(map, start, end);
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
        var neiborghsPos = pathFinder.getNeighbors(map.tryGetPosEntity(creature));
        if(creature.getType() == EntityType.HERBIVORE)
        {
            var currentHerbivore = (Herbivore) creature;
            for(var neibghPos : neiborghsPos)
            {
                var neibgh = map.tryGetEntity(neibghPos);
                if(Grass.class.isInstance(neibgh))
                {
                    currentHerbivore.makeBite(neibgh, map, entitySpawner);
                }
            }
        }
        if(creature.getType() == EntityType.PREDATOR)
        {
            var currentPredator = (Predator) creature;
            for(var neibghPos : neiborghsPos)
            {
                var neibgh = map.tryGetEntity(neibghPos);
                if(Herbivore.class.isInstance(neibgh))
                {
                    currentPredator.makeBite(neibgh, map, entitySpawner);
                }
            }
        }

    }




}

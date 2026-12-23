package actions;

import models.Position;
import utils.BfsPathFinder;
import models.WorldMap;
import models.Grass;
import models.creature.Creature;
import models.creature.Herbivore;
import models.creature.Predator;

import java.util.ArrayList;
import java.util.List;

public class creatureTurnActions implements Action
{
    private WorldMap map;
    private List<Herbivore>  herbivores;
    private List<Predator>  predators;
    private List<Creature> creatures;
    public creatureTurnActions(WorldMap map)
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
            creature.makeMove(map);
        }
    }




}

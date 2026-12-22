package utils;

import models.Position;
import models.WorldMap;

import java.util.ArrayList;
import java.util.List;

public final class WorldMapUtils {
    private WorldMapUtils(){}
    public static boolean isEmpty(Position pos, WorldMap map) {
        return map.GetEntity(pos) == null;
    }
    public static List<Position> getEmptyPos(WorldMap map) {
        List<Position> emptyPositions = new ArrayList<>();
        for (int x = 0; x < map.getWidth(); x++) {
            for (int y = 0; y < map.getHeight(); y++) {
                Position currentPos = new Position(x, y);
                if (isEmpty(currentPos, map)) {
                    emptyPositions.add(currentPos);
                }
            }
        }
        return emptyPositions;
    }
    public static void clearMap(WorldMap map)
    {
        var entities = map.getEntityes();
        if(entities.size() > 0)
        {
            for(var currentEntity : entities)
            {
                map.removeEntity(currentEntity);
            }
        }
    }
}

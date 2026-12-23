package utils;

import models.Entity;
import models.WorldMap;
import models.Position;

import java.util.*;
import java.util.List;

import static utils.WorldMapUtils.getEmptyPos;
import static utils.WorldMapUtils.isEmpty;

public final class BfsPathFinder {

    private static Deque<List<Position>> deque = new ArrayDeque<>();
    private static Set<Position> visited = new HashSet<>();
    private static List<Position> startL = new ArrayList<>();
    private static List<Position> path;
    private static Position node;
    private BfsPathFinder(){}

    public static List<Position> find(WorldMap map, Entity currentEntity, Class<? extends Entity> target)
    {
        Position start = map.GetPosEntity(currentEntity).get();
        deque.clear();
        visited.clear();
        startL.clear();
        startL.add(start);

        deque.add(startL);
        while(!deque.isEmpty())
        {
            path = deque.removeFirst();
            node = path.get(path.size() - 1);

            if(nodeInVisited())
            {
                continue;
            }
            if(target.isInstance(map.GetEntity(node)))
            {
                path.removeFirst();
                if(path.size() > 0)
                {
                    path.removeLast();
                }
                return path;
            }
            visited.add(node);
            for(var neighb : getNeighbors(node))
            {
                addCurrentPath(neighb, map, node, target);
            }
        }
        return Collections.emptyList();
    }
    public static boolean isValidSpawn(WorldMap map)
    {
        var emptyPos = getEmptyPos(map);
        var start  = findStartPosition(map);
        if(start.isEmpty()) { return  false;}
        Deque<Position> deque1 = new ArrayDeque<>();
        visited.clear();

        deque1.add(start.get());
        while(!deque1.isEmpty()) {
            node = deque1.removeFirst();
            if (nodeInVisited() || node == null) {
                continue;
            }
            visited.add(node);
            for (var neighb : getNeighbors(node)) {
                if (isValidPos(neighb, map) && isEmpty(neighb, map))
                {
                    deque1.add(neighb);
                }

            }
        }
        return visited.equals(new HashSet<>(emptyPos));

    }
    private static Optional<Position> findStartPosition(WorldMap map)
    {
        Random random = new Random();
        var emptyPositions = getEmptyPos(map);
        List<Position> emptyPostions = emptyPositions;
        if(emptyPostions.isEmpty())
        {
            return Optional.empty();
        }
        else
        {
            Optional<Position> startPos = Optional.ofNullable(emptyPostions.get(random.nextInt(emptyPostions.size())));
            return  startPos;
        }

    }
    public static boolean isValidPos(Position pos, WorldMap map)
    {
        return pos.x() < map.getWidth() && pos.x() >= 0 && pos.y() < map.getHeight() && pos.y() >= 0;
    }
    public static List<Position> getNeighbors(Position node)
    {
        List<Position> neighbors = new ArrayList<>();
        neighbors.add(new Position(node.x() - 1, node.y()));
        neighbors.add(new Position(node.x(), node.y() - 1));
        neighbors.add(new Position(node.x() + 1, node.y()));
        neighbors.add(new Position(node.x(), node.y() + 1));
        return neighbors;
    }
    private static boolean isEmptyCellOrTarget(Position currentNeibgh, WorldMap map, Class<? extends  Entity> target)
    {
        if(target.isInstance(map.GetEntity(currentNeibgh)))
        {
            return true;
        }
        return isEmpty(currentNeibgh, map);
    }
    private static boolean nodeInVisited()
    {
        return visited.contains(node);
    }
    private static void addCurrentPath(Position neighb, WorldMap map, Position node, Class<? extends Entity> target)
    {
        if(isValidPos(neighb, map) && isEmptyCellOrTarget(neighb,map,target))
        {
            List<Position> nextPath = new ArrayList<>();
            for (int i = 0; i < path.size(); i++)
            {
                nextPath.add(path.get(i));
            }
            nextPath.add(neighb);
            deque.add(nextPath);
        }
    }
}

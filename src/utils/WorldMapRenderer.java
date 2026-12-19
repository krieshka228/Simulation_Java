package utils;

import core.Simulation;
import models.WorldMap;
import models.Entity;
import models.EntitySprite;
import models.Position;

public final class WorldMapRenderer
{
    private static final String CLEAR_BYTES = "\033c";
    private static final int TIME_PAUSE = 1000;
    private static final String EMPTY_CELL_SYMBOL = "🔲";
    private static final String TEXT_FOR_PAUSE = "Нажмите enter для паузы или запуска симуляции.";
    private static final String TEXT_FOR_COUNTER = "Ход: ";
    private WorldMapRenderer(){}

    public static void render(WorldMap map)
    {
        int mapWigth = map.getWidth();
        int mapHeight = map.getHeight();
        consoleClear();
        for(int i = 0; i < mapWigth; i++)
        {
            System.out.println();
            for(int j = 0; j < mapHeight; j++)
            {
                Position position = new Position(i,j);
                Entity getEntity = map.GetEntity(position);
                if(getEntity == null) System.out.print(EMPTY_CELL_SYMBOL);
                else System.out.print(EntitySprite.getSymbol(getEntity.getType()));
            }
        }
        System.out.println();
        System.out.println(TEXT_FOR_COUNTER + Simulation.counter);
        System.out.println(TEXT_FOR_PAUSE);
        startPause();

    }
    private static void consoleClear()
    {
        System.out.print(CLEAR_BYTES);
        System.out.flush();
    }
    private static void startPause()
    {
        try {
            Thread.sleep(TIME_PAUSE);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}

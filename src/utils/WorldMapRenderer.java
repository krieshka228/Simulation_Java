package utils;

import core.Simulation;
import models.WorldMap;
import models.Entity;
import models.EntitySprite;
import models.Position;

public final class WorldMapRenderer
{
    private static final String EMPTY_CELL_SYMBOL = "🔲";
    private static final String CLEAR_BYTES = "\033c";

    private WorldMapRenderer(){}

    public static void render(WorldMap map)
    {
        int mapWigth = map.getWidth();
        int mapHeight = map.getHeight();
        consoleClear();
        for(int i = 0; i < mapWigth; i++)
        {
            System.out.println();
            for(int j = mapHeight; j > 0 ; j--)
            {
                Position position = new Position(i,j);
                Entity getEntity = map.GetEntity(position);
                if(getEntity == null) System.out.print(EMPTY_CELL_SYMBOL);
                else System.out.print(SpriteFactory.getSymbol(getEntity));
            }

        }

    }
    public static void consoleClear()
    {
        System.out.print(CLEAR_BYTES);
        System.out.flush();
    }



}

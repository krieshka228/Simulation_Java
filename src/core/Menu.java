package core;

import models.WorldMap;
import utils.MenuRenderer;

import java.io.IOException;
import java.util.Scanner;

import static utils.WorldMapRenderer.consoleClear;

public class Menu {
    private static final String START = "s";
    private static final String QUIT = "q";
    private static final String WRONG_INPUT = "Неверный ввод, введите ещё раз: ";
    private boolean quit = false;
    private SimulationThread simulationThread;
    public Menu(SimulationThread simulationThread)
    {
        this.simulationThread = simulationThread;

    }
    public void startMenu()
    {
        inputChoice();
    }
    private void inputChoice() {
        while (!quit) {

           MenuRenderer.render();
           Scanner scanner = new Scanner(System.in);
            String input = scanner.nextLine().trim().toLowerCase();
            switch (input)
            {
                case START:
                    simulationThread.start();
                    return;
                case QUIT:
                    consoleClear();
                    quit = true;
                    break;
                default:
                    consoleClear();
                    System.out.println(WRONG_INPUT);
                    break;
            }
        }

    }
}

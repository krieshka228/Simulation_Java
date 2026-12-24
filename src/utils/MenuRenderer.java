package utils;


public final class MenuRenderer {
    private MenuRenderer(){}
    private static final String MENU_TEXT = """
            s - Запуск симуляции
            q - Завершение работы программы""";
    public static void render()
    {
        System.out.println(MENU_TEXT);
    }
}

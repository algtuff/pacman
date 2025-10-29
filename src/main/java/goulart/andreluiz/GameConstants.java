package goulart.andreluiz;

import java.awt.*;

public class GameConstants {
    public static final int COLS = 27;
    public static final int ROWS = 29;
    public static final int TILE = 24;
    public static final int WINDOW_WIDTH = COLS * TILE;
    public static final int WINDOW_HEIGHT = ROWS * TILE;
    public static final int GAME_SPEED = 20;
    public static final Color PELLET_COLOR = new Color( 255, 220, 0 );
    public static final Color DOT_COLOR = new Color( 255, 220, 180 );
    public static final int GHOST_NUMBER = 2;
    public static final int FRACTION = TILE / 6;
    public static final int HUD_HEIGHT = 40;
    public static final int PACMAN_START_X = 17;
    public static final int PACMAN_START_Y = 14;
    public static final int GHOST_START_X = 14;
    public static final int GHOST_START_Y = 14;
    public static final int GHOST_EAT_SCORE = 200;

    public static final String[] BASE = new String[]{
        "###########################",
        "#o...........#...........o#",
        "#.####.#####.#.#####.####.#",
        "#.####.#####.#.#####.####.#",
        "#.####.#####.#.#####.####.#",
        "#.........................#",
        "#.####.##.#######.##.####.#",
        "#.####.##.#######.##.####.#",
        "#......##....#....##......#",
        "######.#####.#.#####.######",
        "     #.#####.#.#####.#     ",
        "     #.##.........##.#     ",
        "     #.##.##FFF##.##.#     ",
        "######.##.#     #.##.######",
        "#.........F     F.........#",
        "######.##.#     #.##.######",
        "     #.##.#######.##.#     ",
        "     #.##.........##.#     ",
        "     #.#####.#.#####.#     ",
        "######.#####.#.#####.######",
        "#......##....#....##......#",
        "#.####.##.#######.##.####.#",
        "#.####.##.#######.##.####.#",
        "#.........................#",
        "#.####.#####.#.#####.####.#",
        "#.####.#####.#.#####.####.#",
        "#.####.#####.#.#####.####.#",
        "#o...........#...........o#",
        "###########################",
    };

}

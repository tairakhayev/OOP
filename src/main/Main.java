package main;

import javax.swing.*;
import java.util.Map;
import java.util.Scanner;


public class Main {
    private static final Map<String, GameMode> modeMap = Map.of(
            "1", GameMode.LIGHT,
            "2", GameMode.HARD,
            "3", GameMode.ZEN
    );

    public static void main(String[] args) {
        GameModeFactory.register(GameMode.LIGHT, LightMode::new);
        GameModeFactory.register(GameMode.HARD, HardMode::new);
        GameModeFactory.register(GameMode.ZEN, ZenMode::new);


        GameMode mode = askGameModeFromUser();

        Game gp = GameModeFactory.create(mode);

        JFrame window = new JFrame("Simple Tetris");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.add(gp);
        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gp.launchGame();
    }

    private static GameMode askGameModeFromUser() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Choose game mode:\n[1] Light Mode\n[2] Hard Mode\n[3] Zen Mode");
            String input = scanner.nextLine().trim();
            GameMode selected = modeMap.get(input);
            if (selected != null) {
                return selected;
            } else {
                System.out.println("Invalid input. Please enter 1 or 2 or 3.");
            }
        }
    }

}

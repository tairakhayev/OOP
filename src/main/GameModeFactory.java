package main;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class GameModeFactory {

    private static final Map<GameMode, Supplier<Game>> registry = new HashMap<>();

    static {
        // Register initial modes
        register(GameMode.LIGHT, LightMode::new);
        register(GameMode.HARD, HardMode::new);
        register(GameMode.ZEN,ZenMode::new);
    }

    public static Game create(GameMode mode) {
        Supplier<Game> supplier = registry.get(mode);
        if (supplier == null) {
            throw new IllegalArgumentException("Unsupported GameMode: " + mode);
        }
        return supplier.get();
    }

    // Extension point — can be called from anywhere
    public static void register(GameMode mode, Supplier<Game> constructor) {
        registry.put(mode, constructor);
    }
}

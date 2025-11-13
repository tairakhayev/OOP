package mino;

import java.util.*;
import java.util.function.Supplier;

public class MinoFactory {

    private final List<Supplier<Mino>> minoSuppliers = Arrays.asList(
            Mino_L1::new,
            Mino_L2::new,
            Mino_Square::new,
            Mino_T::new,
            Mino_Z1::new,
            Mino_Z2::new,
            Mino_Bar::new
    );

    private final Random random = new Random();

    public Mino pickMino() {
        if (minoSuppliers.isEmpty()) {
            throw new IllegalStateException("No mino types available in the factory");
        }

        try {
            int index = random.nextInt(minoSuppliers.size());
            Mino selected = minoSuppliers.get(index).get();
            if (selected == null) {
                throw new RuntimeException("Generated mino is null at index: " + index);
            }
            return selected;
        } catch (RuntimeException e) {
            System.err.println("[ERROR] Failed to generate mino: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}

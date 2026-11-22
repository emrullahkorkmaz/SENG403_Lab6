package juicebar;

import java.util.List;
import java.util.Map;

/**
 * Basket module (written by the Basket team).
 *
 * Specification B1: weight(items) returns the total weight of the basket in GRAMS.
 */
public final class Basket {
    static final Map<String, Integer> WEIGHTS_G = Map.of(
            "Apple Juice (1000ml)", 1100,
            "Orange Juice (1000ml)", 1100,
            "Banana Juice (1000ml)", 1100,
            "Lemon Juice (500ml)", 600,
            "Melon Bike", 9500);

    private Basket() { }

    public static int weight(List<Item> items) {
        int total = 0;
        for (Item item : items) {
            total += WEIGHTS_G.get(item.name()) * item.quantity();
        }
        return total;
    }
}

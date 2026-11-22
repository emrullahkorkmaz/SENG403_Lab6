package juicebar;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

/** Unit tests of the Basket team. They pass. */
class BasketTest {
    @Test
    void twoItems() {
        List<Item> items = List.of(new Item("Apple Juice (1000ml)", 1), new Item("Lemon Juice (500ml)", 2));
        assertEquals(2300, Basket.weight(items)); // grams
    }

    @Test
    void emptyBasketWeighsNothing() {
        assertEquals(0, Basket.weight(List.of()));
    }
}

package juicebar;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Unit tests of the Courier team. They pass. */
class CourierTest {
    @Test
    void ankaraTwoKg() {
        assertEquals(40.00, new Courier().quote(2.0, "Ankara"), 0.001); // 30 + 2 * 5
    }

    @Test
    void startedKilogramCounts() {
        assertEquals(45.00, new Courier().quote(2.1, "Ankara"), 0.001); // 30 + 3 * 5
    }
}

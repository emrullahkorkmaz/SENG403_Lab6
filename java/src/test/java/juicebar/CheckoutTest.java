package juicebar;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import org.junit.jupiter.api.Test;

/** Unit tests of the Checkout team. The courier is replaced by a mock. They pass. */
class CheckoutTest {
    static final List<Item> ITEMS = List.of(new Item("Apple Juice (1000ml)", 2));

    @Test
    void freeDeliveryFrom500() {
        Courier courier = mock(Courier.class);
        assertEquals(0.00, Checkout.deliveryFee(ITEMS, 500.00, "Ankara", courier), 0.001);
        verify(courier, never()).quote(anyDouble(), anyString());
    }

    @Test
    void feeComesFromTheCourier() {
        Courier courier = mock(Courier.class);
        when(courier.quote(anyDouble(), anyString())).thenReturn(42.00);
        assertEquals(42.00, Checkout.deliveryFee(ITEMS, 120.00, "Ankara", courier), 0.001);
        verify(courier, times(1)).quote(anyDouble(), anyString());
    }

    @Test
    void emptyBasketIsAnError() {
        assertThrows(IllegalArgumentException.class,
                () -> Checkout.deliveryFee(List.of(), 120.00, "Ankara", mock(Courier.class)));
    }
}

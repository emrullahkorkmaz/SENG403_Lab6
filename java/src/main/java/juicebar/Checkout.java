package juicebar;

import java.util.List;

/**
 * Checkout module (written by the Checkout team).
 *
 * Specification S1: if the order total is 500.00 TL or more, delivery is free (0.00).
 *   The courier is not asked.
 * Specification S2: otherwise the delivery fee is the courier's price for the weight
 *   of the basket in kilograms and the city of the customer.
 * Specification S3: if the courier service does not answer (CourierDownException),
 *   the fee is the flat fee 59.90 TL.
 * Specification S4: an empty basket throws IllegalArgumentException.
 */
public final class Checkout {
    static final double FREE_FROM = 500.00;
    static final double FLAT_FEE = 59.90;

    private Checkout() { }

    public static double deliveryFee(List<Item> items, double orderTotal, String city, Courier courier) {
        if (items.isEmpty()) {
            throw new IllegalArgumentException("the basket is empty");
        }
        if (orderTotal >= FREE_FROM) {
            return 0.00;
        }
        int weight = Basket.weight(items);
        try {
            return courier.quote(weight, city);
        } catch (IllegalStateException e) {
            return FLAT_FEE;
        }
    }
}

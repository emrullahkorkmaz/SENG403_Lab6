package juicebar;

/**
 * Courier client (written by the Courier team).
 *
 * In the real shop this class asks the courier company's web service for a price.
 * In the lab it uses the same price list locally, so you can run it without the internet.
 *
 * Specification C1: quote(weightKg, city) returns the delivery price in TL.
 *   - Base price: Ankara 30.00, Istanbul 40.00, every other city 50.00.
 *   - Plus 5.00 TL for each started kilogram (2.1 kg counts as 3 kg).
 *   - Parcels over 30 kg: plus 100.00 TL heavy-parcel fee.
 *   - weightKg must be more than 0, otherwise IllegalArgumentException.
 * Specification C2: when the courier web service does not answer,
 * quote() throws CourierDownException.
 */
public class Courier {
    public double quote(double weightKg, String city) {
        if (weightKg <= 0) {
            throw new IllegalArgumentException("weight must be more than 0 kg");
        }
        double base = switch (city) {
            case "Ankara" -> 30.00;
            case "Istanbul" -> 40.00;
            default -> 50.00;
        };
        double price = base + 5.00 * Math.ceil(weightKg);
        if (weightKg > 30) {
            price += 100.00;
        }
        return Math.round(price * 100) / 100.0;
    }
}

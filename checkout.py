"""Checkout module (written by the Checkout team).

Specification S1: if the order total is 500.00 TL or more, delivery is
free (0.00). The courier is not asked.
Specification S2: otherwise the delivery fee is the courier's price for
the weight of the basket in kilograms and the city of the customer.
Specification S3: if the courier service does not answer (CourierDown),
the fee is the flat fee 59.90 TL.
Specification S4: an empty basket raises ValueError.
"""
from basket import basket_weight
from courier import CourierDown

FREE_FROM = 500.00
FLAT_FEE = 59.90


def delivery_fee(items, order_total, city, courier):
    if not items:
        raise ValueError("the basket is empty")
    if order_total >= FREE_FROM:
        return 0.00
    weight_kg = basket_weight(items) / 1000   # basket gives GRAMS (B1), courier wants KILOGRAMS (C1)
    try:
        return courier.quote(weight_kg, city)
    except CourierDown:                       # rule C2/S3: the courier raises CourierDown
        return FLAT_FEE

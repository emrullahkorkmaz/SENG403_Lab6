"""Basket module (written by the Basket team).

Specification B1: basket_weight(items) returns the total weight of the
basket in GRAMS. items is a list of (product name, quantity) pairs.
"""

WEIGHTS_G = {
    "Apple Juice (1000ml)": 1100,
    "Orange Juice (1000ml)": 1100,
    "Banana Juice (1000ml)": 1100,
    "Lemon Juice (500ml)": 600,
    "Melon Bike": 9500,
}


def basket_weight(items):
    total = 0
    for name, qty in items:
        total += WEIGHTS_G[name] * qty
    return total

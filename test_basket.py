# Unit tests of the Basket team. They pass.
from basket import basket_weight


def test_two_items():
    items = [("Apple Juice (1000ml)", 1), ("Lemon Juice (500ml)", 2)]
    assert basket_weight(items) == 2300  # grams


def test_empty_basket_weighs_nothing():
    assert basket_weight([]) == 0

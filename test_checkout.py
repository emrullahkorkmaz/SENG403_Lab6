# Unit tests of the Checkout team. The courier is replaced by a mock.
# They pass.
from unittest.mock import Mock

import pytest

from checkout import delivery_fee

ITEMS = [("Apple Juice (1000ml)", 2)]


def test_free_delivery_from_500():
    courier = Mock()
    assert delivery_fee(ITEMS, 500.00, "Ankara", courier) == 0.00
    courier.quote.assert_not_called()


def test_fee_comes_from_the_courier():
    courier = Mock()
    courier.quote.return_value = 42.00
    assert delivery_fee(ITEMS, 120.00, "Ankara", courier) == 42.00
    # strong: checks WHAT Checkout sends to the courier (rule S2: weight in kg, city)
    courier.quote.assert_called_once_with(pytest.approx(2.2), "Ankara")


def test_empty_basket_is_an_error():
    with pytest.raises(ValueError):
        delivery_fee([], 120.00, "Ankara", Mock())

# Part B: the three real modules together (component integration, bottom-up).
import pytest

from checkout import delivery_fee
from courier import Courier, CourierDown

# B0, by hand from the rules:
#   B1: 2 x Apple Juice (1000ml) = 2 x 1100 g = 2200 g = 2.2 kg
#   C1: Ankara 30.00 + 3 started kg x 5.00 = 45.00 TL   (2.2 kg counts as 3 kg, not over 30 kg)
#   S2: total 120.00 < 500.00, so the fee is the courier's price
ITEMS = [("Apple Juice (1000ml)", 2)]


# Step B1: real Basket + real Courier + real Checkout, no mock
def test_real_parts_work_together():
    assert delivery_fee(ITEMS, 120.00, "Ankara", Courier()) == pytest.approx(45.00)


# Step B2: a stub for a courier service that is down
class CourierDownStub:
    """Always behaves like a courier web service that does not answer (rule C2)."""
    def quote(self, weight_kg, city):
        raise CourierDown("the courier service does not answer")


def test_flat_fee_when_courier_is_down():
    # rule S3: courier down -> flat fee 59.90 TL
    assert delivery_fee(ITEMS, 120.00, "Ankara", CourierDownStub()) == pytest.approx(59.90)

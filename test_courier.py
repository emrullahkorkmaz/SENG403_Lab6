# Unit tests of the Courier team. They pass.
from courier import Courier


def test_ankara_two_kg():
    assert Courier().quote(2.0, "Ankara") == 40.00   # 30 + 2 * 5


def test_started_kilogram_counts():
    assert Courier().quote(2.1, "Ankara") == 45.00   # 30 + 3 * 5

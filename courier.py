"""Courier client (written by the Courier team).

In the real shop this class asks the courier company's web service for a
price. In the lab it uses the same price list locally, so you can run it
without the internet.

Specification C1: quote(weight_kg, city) returns the delivery price in TL.
  - Base price: Ankara 30.00, Istanbul 40.00, every other city 50.00.
  - Plus 5.00 TL for each started kilogram (2.1 kg counts as 3 kg).
  - Parcels over 30 kg: plus 100.00 TL heavy-parcel fee.
  - weight_kg must be more than 0, otherwise ValueError.
Specification C2: when the courier web service does not answer, quote()
raises CourierDown.
"""
import math

BASE_PRICE = {"Ankara": 30.00, "Istanbul": 40.00}
OTHER_CITY = 50.00
PER_KG = 5.00
HEAVY_LIMIT_KG = 30
HEAVY_FEE = 100.00


class CourierDown(Exception):
    """The courier web service did not answer."""


class Courier:
    def quote(self, weight_kg, city):
        if weight_kg <= 0:
            raise ValueError("weight must be more than 0 kg")
        price = BASE_PRICE.get(city, OTHER_CITY) + PER_KG * math.ceil(weight_kg)
        if weight_kg > HEAVY_LIMIT_KG:
            price += HEAVY_FEE
        return round(price, 2)

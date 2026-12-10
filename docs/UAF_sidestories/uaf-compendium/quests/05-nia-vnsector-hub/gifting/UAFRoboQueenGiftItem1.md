# UAFRoboQueenGiftItem1

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 783 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenGiftItem1`

## How it starts / trigger

- **Trigger:** `RoboQueenAvailableGiftOptions`
- **Reached from:**
  - [UAFRoboQueenGift](UAFRoboQueenGift.md) (script: "FireAll RoboQueenAvailableGiftOptions")

## Conditions and variables checked

```
PlayerHasCargo uaf_bakery_product_3 750
!$UAFRoboQueenSnackGifted
```

Variables / flags checked: `$UAFRoboQueenSnackGifted`

Condition commands: `PlayerHasCargo`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""I have arrived with a shipment full of pastries.""** (`UAFRoboQueenSnackGift`)
  - Leads to: [UAFRoboQueenGiftItem1Gifted](UAFRoboQueenGiftItem1Gifted.md)
  - Availability: always shown

## Full script

```
(empty)
```

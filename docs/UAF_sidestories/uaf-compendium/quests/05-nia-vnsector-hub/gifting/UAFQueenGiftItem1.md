# UAFQueenGiftItem1

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 774 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenGiftItem1`

## How it starts / trigger

- **Trigger:** `QueenAvailableGiftOptions`
- **Reached from:**
  - [UAFQueenGift](UAFQueenGift.md) (script: "FireAll QueenAvailableGiftOptions")

## Conditions and variables checked

```
PlayerHasCargo uaf_bakery_choco_lava 400
PlayerHasCargo uaf_bakery_product_2 200
PlayerHasCargo uaf_bakery_product_3 200
!$UAFQueenSnackGifted
```

Variables / flags checked: `$UAFQueenSnackGifted`

Condition commands: `PlayerHasCargo`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""I have arrived with the requested pastries, your highness.""** (`UAFQueenSnackGift`)
  - Leads to: [UAFQueenGiftItem1Gifted](UAFQueenGiftItem1Gifted.md)
  - Availability: always shown

## Full script

```
(empty)
```

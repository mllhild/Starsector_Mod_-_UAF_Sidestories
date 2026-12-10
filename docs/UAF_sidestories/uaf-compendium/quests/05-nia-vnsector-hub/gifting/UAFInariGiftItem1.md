# UAFInariGiftItem1

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 761 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFInariGiftItem1`

## How it starts / trigger

- **Trigger:** `InariAvailableGiftOptions`
- **Reached from:**
  - [UAFInariGift](UAFInariGift.md) (script: "FireAll InariAvailableGiftOptions")

## Conditions and variables checked

```
PlayerHasCargo uaf_bakery_choco_lava
```

Condition commands: `PlayerHasCargo`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""Would you like a cake I brought from New Aurora?""** (`UAFInariCake`)
  - Leads to: [UAFInariGiftItem1Gifted](UAFInariGiftItem1Gifted.md)
  - Availability: always shown

## Full script

```
(empty)
```

# UAFNiaGiftItem1

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 733 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaGiftItem1`

## How it starts / trigger

- **Trigger:** `NiaAvailableGiftOptions`
- **Reached from:**
  - [UAFNiaGift](UAFNiaGift.md) (script: "FireAll NiaAvailableGiftOptions")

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

- **""Would you like a cake I brought from New Aurora?""** (`UAFNiaCake`)
  - Leads to: [UAFNiaGiftItem1Gifted](UAFNiaGiftItem1Gifted.md)
  - Availability: always shown

## Full script

```
(empty)
```

# UAFNiaGiftItem3

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 737 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaGiftItem3`

## How it starts / trigger

- **Trigger:** `NiaAvailableGiftOptions`
- **Reached from:**
  - [UAFNiaGift](UAFNiaGift.md) (script: "FireAll NiaAvailableGiftOptions")

## Conditions and variables checked

```
PlayerHasCargo uaf_bakery_choco_lava 300
!$NiaSnackGifted
```

Variables / flags checked: `$NiaSnackGifted`

Condition commands: `PlayerHasCargo`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""I have a snack package for you""** (`UAFNiaSnack`)
  - Leads to: [UAFNiaGiftItem3Gifted_1](UAFNiaGiftItem3Gifted_1.md), [UAFNiaGiftItem3Gifted](UAFNiaGiftItem3Gifted.md)
  - Availability: always shown

## Full script

```
(empty)
```

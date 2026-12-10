# UAFNiaGiftItem2

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 735 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaGiftItem2`

## How it starts / trigger

- **Trigger:** `NiaAvailableGiftOptions`
- **Reached from:**
  - [UAFNiaGift](UAFNiaGift.md) (script: "FireAll NiaAvailableGiftOptions")

## Conditions and variables checked

```
PlayerHasCargo food
$player.sawNiaKittenAlready
```

Variables / flags checked: `$player.sawNiaKittenAlready`

Condition commands: `PlayerHasCargo`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **""I happened to have a stack of cat food, do you want it?""** (`UAFNiaCatFood`)
  - Leads to: [UAFNiaGiftItem2Gifted](UAFNiaGiftItem2Gifted.md)
  - Availability: always shown

## Full script

```
(empty)
```

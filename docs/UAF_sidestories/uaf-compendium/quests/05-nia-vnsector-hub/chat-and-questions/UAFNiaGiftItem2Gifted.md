# UAFNiaGiftItem2Gifted

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 736 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaGiftItem2Gifted`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaCatFood`.
- **Reached from:**
  - [UAFNiaGiftItem2](UAFNiaGiftItem2.md) (option: ""I happened to have a stack of cat food, do you want it?"")

## Conditions and variables checked

```
$option == UAFNiaCatFood
PlayerHasCargo food
```

Variables / flags checked: `$option`

Condition commands: `PlayerHasCargo`

Variables / flags set:

```
$NiaGifted = true 5
```

## Text shown

> "Ah? cat food for Inna, you said? well, put it in the basket, truthfully, I already have stocked up food for Inna in my office, she has her own piles of cat food I imported back from home. But thanks! I appreciate your gift." 
>
> Nia smiles warmly at you as she raises Inna the Kitten to be able to be seen through monitor before she puts it down again, both of them looks satisfied with your gift.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
$NiaGifted = true 5
AdjustRepActivePerson WELCOMING 1
AddRemoveCommodity food -1 true
```

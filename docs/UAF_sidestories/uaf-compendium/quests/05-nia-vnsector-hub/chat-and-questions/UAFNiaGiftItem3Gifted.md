# UAFNiaGiftItem3Gifted

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 739 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaGiftItem3Gifted`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaSnack`.
- **Reached from:**
  - [UAFNiaGiftItem3](UAFNiaGiftItem3.md) (option: ""I have a snack package for you"")

## Conditions and variables checked

```
$option == UAFNiaSnack
PlayerHasCargo uaf_bakery_choco_lava 300
$NiaSnackGiftedFirstTime
```

Variables / flags checked: `$NiaSnackGiftedFirstTime`, `$option`

Condition commands: `PlayerHasCargo`

Variables / flags set:

```
$NiaSnackGifted = true 90
$NiaGifted = true 5
```

## Text shown

> "Ah, I-. I mean, me and my staff has been waiting for another of your package, thanks again! We really enjoyed the one you gave previously too"
>
> She seems to be happy when it comes to the choco lava

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
$NiaSnackGifted = true 90
$NiaGifted = true 5
AdjustRepActivePerson FRIENDLY 10
AddRemoveCommodity uaf_bakery_choco_lava -300 true
```

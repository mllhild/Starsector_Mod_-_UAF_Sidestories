# UAFNiaGiftItem3Gifted_1

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 738 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaGiftItem3Gifted_1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaSnack`.
- **Reached from:**
  - [UAFNiaGiftItem3](UAFNiaGiftItem3.md) (option: ""I have a snack package for you"")

## Conditions and variables checked

```
$option == UAFNiaSnack
PlayerHasCargo uaf_bakery_choco_lava 300
```

Variables / flags checked: `$option`

Condition commands: `PlayerHasCargo`

Variables / flags set:

```
$NiaSnackGifted = true 90
$NiaSnackGiftedFirstTime = true
$NiaGifted = true 5
```

## Text shown

> "Oh, wow, you really get so many Choco lava."
>
> She seems to be taken by surprise seeing you bringing a bunch of choco lava to her before smiling happily.
>
> "Right, I'll share these around to my staff, thank you for your donation, they will surely love this."

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
$NiaSnackGifted = true 90
$NiaSnackGiftedFirstTime = true
$NiaGifted = true 5
AdjustRepActivePerson FRIENDLY 10
AddRemoveCommodity uaf_bakery_choco_lava -300 true
```

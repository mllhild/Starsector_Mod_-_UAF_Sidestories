# UAFInariGiftItem2Gifted

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 766 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFInariGiftItem2Gifted`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFInariSnack`.
- **Reached from:**
  - [UAFInariGiftItem2](UAFInariGiftItem2.md) (option: ""I have a snack package for you"")

## Conditions and variables checked

```
$option == UAFInariSnack
PlayerHasCargo uaf_bakery_product_3 350
$InariSnackGiftedFirstTime
```

Variables / flags checked: `$InariSnackGiftedFirstTime`, `$option`

Condition commands: `PlayerHasCargo`

Variables / flags set:

```
$InariSnackGifted = true 90
$InariGifted = true 5
```

## Text shown

> "Thank you for your contributions again, captain!~ You are winning my favor if you kept doing this~"
>
> She chuckles and receives your snack package gift.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
$InariSnackGifted = true 90
$InariGifted = true 5
AdjustRepActivePerson FRIENDLY 10
AddRemoveCommodity uaf_bakery_product_3 -350 true
```
